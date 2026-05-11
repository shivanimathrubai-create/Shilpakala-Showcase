package com.example.shilpakala1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        val imageList = listOf(

            R.drawable.sculpture1,
            R.drawable.sculpture2,
            R.drawable.sculpture3,
            R.drawable.sculpture4,
            R.drawable.sculpture5,
            R.drawable.sculpture6,
            R.drawable.sculpture7,
            R.drawable.sculpture8,
            R.drawable.sculpture9,
            R.drawable.sculpture10,
            R.drawable.sculpture11,
            R.drawable.sculpture12,
            R.drawable.sculpture13,
            R.drawable.sculpture14,
            R.drawable.sculpture15,
            R.drawable.sculpture16,
            R.drawable.sculpture17,
            R.drawable.sculpture18,
            R.drawable.sculpture19,
            R.drawable.sculpture20
        )

        recyclerView.layoutManager = GridLayoutManager(this, 2)

        recyclerView.adapter = ImageAdapter(imageList, this)
    }
}