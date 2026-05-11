package com.example.shilpakala1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FavoritesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        //  GET DATA FROM GALLERY ACTIVITY STATIC LIST
        val favorites = GalleryActivity.artworkList.filter { artwork ->
            artwork.isFavorite
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ArtworkAdapter(favorites) { }
    }
}
