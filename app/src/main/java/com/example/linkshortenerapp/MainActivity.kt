package com.example.linkshortenerapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.linkshortenerapp.adapters.ShortLinkAdapter
import com.example.linkshortenerapp.models.ShortLink

class MainActivity : AppCompatActivity() {

    private lateinit var shortNameInput: EditText
    private lateinit var originalUrlInput: EditText
    private lateinit var addButton: Button
    private lateinit var listView: ListView

    private val links = mutableListOf<ShortLink>()
    private lateinit var adapter: ShortLinkAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        shortNameInput = findViewById(R.id.shortNameInput)
        originalUrlInput = findViewById(R.id.originalUrlInput)
        addButton = findViewById(R.id.addButton)
        listView = findViewById(R.id.listView)

        adapter = ShortLinkAdapter(this, links)
        listView.adapter = adapter

        addButton.setOnClickListener {
            addLink()
        }

        listView.setOnItemClickListener {_, _, position, _ ->
            openLink(links[position].originalUrl)
        }
    }

    private fun addLink() {
        val shortName = shortNameInput.text.toString().trim()
        val originalUrl = originalUrlInput.text.toString().trim()

        if (shortName.isEmpty() || originalUrl.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (links.any { it.shortName == shortName}) {
            Toast.makeText(this, "Short name already exists", Toast.LENGTH_SHORT).show()
            return
        }

        val link = ShortLink(shortName, originalUrl)
        links.add(link)
        adapter.notifyDataSetChanged()

        shortNameInput.text.clear()
        originalUrlInput.text.clear()

    }

    private fun openLink(url: String) {
        var finalUrl = url
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            finalUrl = "http://$url"
        }

        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(finalUrl))
        startActivity(intent)
    }
}