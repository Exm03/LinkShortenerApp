package com.example.linkshortenerapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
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

        listView.setOnItemClickListner {_, _, position, _ ->
            openLink(links[position].originalUrl)
        }
    }

    private
}