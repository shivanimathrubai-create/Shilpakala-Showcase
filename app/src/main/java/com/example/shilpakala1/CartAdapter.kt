package com.example.shilpakala1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase

class CartAdapter(
    private val onQuantityChanged: () -> Unit,
    private val list: ArrayList<CartItem>
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val image = view.findViewById<ImageView>(R.id.cartImage)

        val name = view.findViewById<TextView>(R.id.cartName)

        val price = view.findViewById<TextView>(R.id.cartPrice)

        val removeBtn = view.findViewById<Button>(R.id.removeBtn)

        val plusButton: Button =
            itemView.findViewById(R.id.plusButton)

        val minusButton: Button =
            itemView.findViewById(R.id.minusButton)

        val quantityText: TextView =
            itemView.findViewById(R.id.quantityText)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cart_item, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int {

        return list.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.name.text = item.name

        holder.price.text = item.price

        holder.image.setImageResource(
            item.image ?: 0
        )

        holder.quantityText.text =
            item.quantity.toString()

        holder.plusButton.setOnClickListener {

            item.quantity++

            holder.quantityText.text =
                item.quantity.toString()

            holder.price.text =
                "₹${item.price?.replace("₹", "")?.toInt()!! * item.quantity}"

            onQuantityChanged()
        }

        holder.minusButton.setOnClickListener {

            if (item.quantity > 1) {

                item.quantity--

                holder.quantityText.text =
                    item.quantity.toString()

                holder.price.text =
                    "₹${item.price?.replace("₹", "")?.toInt()!! * item.quantity}"

                onQuantityChanged()
            }
        }


        holder.removeBtn.setOnClickListener {

            FirebaseDatabase.getInstance()
                .getReference("Cart")
                .child(item.id!!)
                .removeValue()
        }
    }
}