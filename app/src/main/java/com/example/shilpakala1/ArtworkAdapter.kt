package com.example.shilpakala1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ArtworkAdapter(
    private val artworkList: List<Artwork>,
    private val onItemClick: (Artwork) -> Unit
) : RecyclerView.Adapter<ArtworkAdapter.ArtworkViewHolder>() {

    private var fullList: List<Artwork> = artworkList
    private var filteredList: MutableList<Artwork> = artworkList.toMutableList()

    class ArtworkViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.artImage)
        val favoriteButton: ImageButton = itemView.findViewById(R.id.favoriteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtworkViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_artwork, parent, false)
        return ArtworkViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArtworkViewHolder, position: Int) {

        val artwork = filteredList[position]
        val context = holder.itemView.context

        holder.imageView.setImageResource(artwork.image)

        holder.itemView.setOnClickListener {
            onItemClick(artwork)
        }

        if (artwork.isFavorite) {
            holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_off)
        }

        holder.favoriteButton.setOnClickListener {

            artwork.isFavorite = !artwork.isFavorite

            notifyItemChanged(position)

            if (artwork.isFavorite) {
                Toast.makeText(context, "Added to Favorites", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Removed from Favorites", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int {
        return filteredList.size
    }

    //  SEARCH FUNCTION
    fun filter(text: String) {
        filteredList.clear()

        if (text.isEmpty()) {
            filteredList.addAll(fullList)
        } else {
            val query = text.lowercase()

            for (item in fullList) {
                if (item.title.lowercase().contains(query)) {
                    filteredList.add(item)
                }
            }
        }

        notifyDataSetChanged()
    }
}