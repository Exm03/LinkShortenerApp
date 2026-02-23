package com.example.linkshortenerapp.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import com.example.linkshortenerapp.R
import com.example.linkshortenerapp.models.ShortLink

class ShortLinkAdapter(context: Context,
    private val links: List<ShortLink>
) : ArrayAdapter<ShortLink>(context, 0, links) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_link, parent, false)
        val link = links[position]

        val shortNameText = view.findViewById<TextView>(R.id.shortNameText)


        shortNameText.text = "Shortener: ${link.shortName}"

        return view

    }

}