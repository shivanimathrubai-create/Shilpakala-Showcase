package com.example.shilpakala1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HeritageAdapter(
    private val heritageList: List<Heritage>
) : RecyclerView.Adapter<HeritageAdapter.HeritageViewHolder>() {

    class HeritageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val image: ImageView = itemView.findViewById(R.id.heritageImage)
        val periodText: TextView = itemView.findViewById(R.id.periodText)
        val titleText: TextView = itemView.findViewById(R.id.titleText)
        val descText: TextView = itemView.findViewById(R.id.descText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeritageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_heritage, parent, false)
        return HeritageViewHolder(view)
    }

    override fun onBindViewHolder(holder: HeritageViewHolder, position: Int) {

        val item = heritageList[position]

        holder.image.setImageResource(item.image)
        holder.periodText.text = item.period
        holder.titleText.text = item.title
        holder.descText.text = item.description
    }

    override fun getItemCount(): Int {
        return heritageList.size
    }
}