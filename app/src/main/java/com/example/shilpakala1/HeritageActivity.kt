package com.example.shilpakala1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HeritageActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var heritageAdapter: HeritageAdapter
    private lateinit var heritageList: List<Heritage>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_heritage)

        recyclerView = findViewById(R.id.recyclerView)

        heritageList = listOf(

            Heritage(
                R.drawable.hoysala,
                "11th – 14th Century",
                "Hoysala Architecture",
                "The Hoysala dynasty produced some of India’s most intricate temple sculptures. Using soapstone, artisans achieved unprecedented detail in depicting deities, celestial beings, and mythological narratives. Their temples are distinguished by star-shaped platforms, lathe-turned pillars, and narrative panels that showcase both technical mastery and storytelling in stone."
            ),

            Heritage(
                R.drawable.pallava,
                "6th – 9th Century",
                "Pallava Tradition",
                "The Pallava sculptors pioneered rock-cut architecture in South India. Their monumental works at Mahabalipuram demonstrate mastery in carving three-dimensional art directly from living rock. Dynamic poses and graceful forms defined this tradition, influencing centuries of Indian sculpture and establishing a foundation for later dynasties."
            ),

            Heritage(
                R.drawable.chola,
                "9th – 13th Century",
                "Chola Mastery",
                "The Chola period represents a golden age of South Indian sculpture. Bronze casting reached perfection, particularly in depictions of Nataraja, while stone sculptures embodied classical proportions, technical precision, and spiritual expression. These works integrated seamlessly with temple architecture, reflecting both artistic excellence and devotional depth."
            ),

            Heritage(
                R.drawable.modern,
                "Contemporary Era",
                "Modern Revival",
                "Today’s master sculptors preserve ancient techniques while adapting them for modern contexts. Training under traditional gurus, they maintain spiritual and technical heritage while serving contemporary patrons worldwide. Their work emphasizes eco-friendly practices, sacred geometry, and global appreciation, ensuring that each sculpture continues India’s living cultural identity."
            )

        )

        heritageAdapter = HeritageAdapter(heritageList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = heritageAdapter
    }
}
