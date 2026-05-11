package com.example.shilpakala1

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class OrderHistoryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    private lateinit var emptyText: TextView

    private lateinit var database: DatabaseReference

    private lateinit var orderList: ArrayList<CartItem>

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_order_history)

        recyclerView =
            findViewById(R.id.orderRecyclerView)

        emptyText =
            findViewById(R.id.emptyText)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        orderList = ArrayList()

        val adapter = OrderAdapter(orderList)

        recyclerView.adapter = adapter

        database = FirebaseDatabase
            .getInstance()
            .getReference("Orders")

        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                orderList.clear()

                for (data in snapshot.children) {

                    val item =
                        data.getValue(CartItem::class.java)

                    if (item != null) {

                        orderList.add(item)
                    }
                }

                adapter.notifyDataSetChanged()

                if (orderList.isEmpty()) {

                    emptyText.visibility = View.VISIBLE

                    recyclerView.visibility = View.GONE

                } else {

                    emptyText.visibility = View.GONE

                    recyclerView.visibility = View.VISIBLE
                }
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }
}