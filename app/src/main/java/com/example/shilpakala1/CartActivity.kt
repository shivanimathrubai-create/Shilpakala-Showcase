package com.example.shilpakala1

import android.widget.Button
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class CartActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView

    lateinit var list: ArrayList<CartItem>

    lateinit var database: DatabaseReference

    lateinit var totalText: TextView

    lateinit var checkoutButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        totalText = findViewById(R.id.totalText)

        checkoutButton =
            findViewById(R.id.checkoutButton)

        recyclerView = findViewById(R.id.cartRecyclerView)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        list = ArrayList()

        val adapter = CartAdapter(
            {
                calculateTotal()
            },
            list
        )
        recyclerView.adapter = adapter

        database = FirebaseDatabase.getInstance()
            .getReference("Cart")

        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                list.clear()

                for (data in snapshot.children) {

                    val item = data.getValue(CartItem::class.java)

                    if (item != null) {

                        list.add(item)
                    }
                }
                adapter.notifyDataSetChanged()

                calculateTotal()

            }

            override fun onCancelled(error: DatabaseError) {

            }
        })

        checkoutButton.setOnClickListener {

            val ordersRef = FirebaseDatabase
                .getInstance()
                .getReference("Orders")

            for (item in list) {

                val orderId = ordersRef.push().key!!

                ordersRef.child(orderId)
                    .setValue(item)
            }

            FirebaseDatabase.getInstance()
                .getReference("Cart")
                .removeValue()

            startActivity(

                Intent(
                    this,
                    OrderPlacedActivity::class.java
                )
            )
        }
    }
    private fun calculateTotal() {

        var total = 0

        for (item in list) {

            val  itemPrice = item.price
                ?.replace("₹", "")
                ?.trim()
                ?.toIntOrNull() ?: 0

            total += itemPrice * item.quantity
        }

        totalText.text = "Total: ₹$total"
    }

}