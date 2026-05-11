package com.example.shilpakala1

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OrderAdapter(
    private val orderList: List<CartItem>
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val image =
            itemView.findViewById<ImageView>(R.id.orderImage)

        val name =
            itemView.findViewById<TextView>(R.id.orderName)

        val price =
            itemView.findViewById<TextView>(R.id.orderPrice)

        val quantity =
            itemView.findViewById<TextView>(R.id.orderQuantity)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OrderViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)

        return OrderViewHolder(view)
    }

    override fun getItemCount(): Int {

        return orderList.size
    }

    override fun onBindViewHolder(
        holder: OrderViewHolder,
        position: Int
    ) {

        val item = orderList[position]

        holder.name.text = item.name

        holder.price.text = item.price

        holder.quantity.text =
            "Quantity: ${item.quantity}"

        item.image?.let {

            holder.image.setImageResource(it)
        }
    }
}
