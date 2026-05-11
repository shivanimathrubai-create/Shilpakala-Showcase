package com.example.shilpakala1

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val imageView = findViewById<ImageView>(R.id.detailImage)
        val titleView = findViewById<TextView>(R.id.detailTitle)
        val descriptionView = findViewById<TextView>(R.id.detailDescription)
        val inquireBtn = findViewById<Button>(R.id.detailInquireBtn)
        val addCartBtn = findViewById<Button>(R.id.addCartBtn)

        val image = intent.getIntExtra("image", 0)

        val title = intent.getStringExtra("title") ?: ""

        val description = intent.getStringExtra("description") ?: ""

        imageView.setImageResource(image)

        titleView.text = title

        descriptionView.text = description

        addCartBtn.setOnClickListener {

            val database = FirebaseDatabase.getInstance()

            val cartRef = database.getReference("Cart")
                .push()

            val cartId = cartRef.key

            val item = CartItem(
                cartId,
                title,
                "₹500",
                image
            )


            cartRef.setValue(item)

            Toast.makeText(
                this,
                "Added to Cart",
                Toast.LENGTH_SHORT
            ).show()
        }

        inquireBtn.setOnClickListener {

            val url =
                "https://wa.me/919999999999?text=I am interested in $title"

            val whatsappIntent = Intent(Intent.ACTION_VIEW)

            whatsappIntent.data = Uri.parse(url)

            startActivity(whatsappIntent)
        }
    }
}