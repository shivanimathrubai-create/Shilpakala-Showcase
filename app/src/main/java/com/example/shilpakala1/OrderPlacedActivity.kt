package com.example.shilpakala1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class OrderPlacedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_order_placed)

        val continueButton =
            findViewById<Button>(R.id.continueButton)

        continueButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    GalleryActivity::class.java
                )
            )

            finish()
        }
    }
}