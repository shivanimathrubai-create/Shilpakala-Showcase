package com.example.shilpakala1

import android.content.Intent
import com.google.firebase.FirebaseApp
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)

        setContentView(R.layout.activity_main)

        val galleryButton = findViewById<Button>(R.id.galleryButton)
        val timelineButton = findViewById<Button>(R.id.timelineButton)
        val heritageButton = findViewById<Button>(R.id.heritageButton)
        val inquiryButton = findViewById<Button>(R.id.inquiryButton)
        val cartButton = findViewById<Button>(R.id.cartButton)

        galleryButton.setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        timelineButton.setOnClickListener {
            startActivity(Intent(this, TimelineActivity::class.java))
        }

        heritageButton.setOnClickListener {
            startActivity(Intent(this, HeritageActivity::class.java))
        }

        inquiryButton.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/919999999999")
            )
            startActivity(intent)
        }

        cartButton.setOnClickListener {

            startActivity(
                Intent(this, CartActivity::class.java)
            )
        }
    }
}