package com.example.shilpakala1

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ImageAdapter(
    private val imageList: List<Int>,
    private val activity: HomeActivity
) : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val imageView: ImageView = view.findViewById(R.id.imageView)

        val favoriteButton: ImageButton =
            view.findViewById(R.id.favoriteButton)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ImageViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)

        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ImageViewHolder,
        position: Int
    ) {

        Glide.with(activity)
            .load(imageList[position])
            .into(holder.imageView)

        holder.imageView.setOnClickListener {

            val intent =
                Intent(activity, DetailsActivity::class.java)

            intent.putExtra("image", imageList[position])

            activity.startActivity(intent)
        }

        holder.favoriteButton.setOnClickListener {

            val userId = auth.currentUser?.uid

            val favoriteData = hashMapOf(
                "image" to imageList[position].toString()
            )

            if (userId != null) {

                db.collection("users")
                    .document(userId)
                    .collection("favorites")
                    .add(favoriteData)
                    .addOnSuccessListener {

                        Toast.makeText(
                            activity,
                            "Added to Favorites",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        }
    }

    override fun getItemCount(): Int {
        return imageList.size
    }
}