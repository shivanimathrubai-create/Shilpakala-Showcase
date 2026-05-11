package com.example.shilpakala1

import android.widget.EditText
import android.text.TextWatcher
import android.text.Editable
import android.widget.Button
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView


    private lateinit var searchBox: EditText

    private lateinit var artworkAdapter: ArtworkAdapter


    companion object {
        lateinit var artworkList: MutableList<Artwork>
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        searchBox = findViewById(R.id.searchBox)

        val favButton = findViewById<Button>(R.id.favPageBtn)

        favButton.setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }

        val ordersButton =
            findViewById<Button>(R.id.ordersButton)

        ordersButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    OrderHistoryActivity::class.java
                )
            )
        }


        recyclerView = findViewById(R.id.recyclerView)

        artworkList = mutableListOf(

            Artwork(
                R.drawable.sculpture1,
                "Lord Ganesha with Consort",
                "A finely carved panel showing Lord Ganesha, the elephant-headed deity, holding a lotus flower, accompanied by another figure. The intricate floral motifs highlight prosperity and divine blessings."
            ),

            Artwork(
                R.drawable.sculpture2,
                "Reclining deity with bull",
                "This sculpture depicts a serene deity resting under a tree beside a bull, symbolizing Lord Shiva with Nandi. The tree and ornaments emphasize harmony between divinity, nature, and animals."
            ),

            Artwork(
                R.drawable.sculpture3,
                "Nandi Bull Head",
                "A detailed carving of Nandi, the sacred bull and vehicle of Lord Shiva. The jewelry and decorative patterns reflect reverence and the importance of Nandi in temple traditions."
            ),

            Artwork(
                R.drawable.sculpture4,
                "Standing Deity in Dynamic Pose",
                "A deity figure carved in a graceful, energetic stance, adorned with ornaments and surrounded by elaborate motifs. This represents divine power and artistic mastery in temple sculpture."
            ),

            Artwork(
                R.drawable.sculpture5,
                "Multi-Headed Ganesha",
                "A rare depiction of Lord Ganesha with multiple heads and arms, richly decorated with symbolic objects. This form emphasizes Ganesha’s role as the remover of obstacles and master of knowledge."
            ),

            Artwork(
                R.drawable.sculpture6,
                "Deity with Attendants",
                "A central deity surrounded by smaller figures and floral carvings, typical of temple wall panels. The composition symbolizes divine authority, protection, and community worship."
            ),

            Artwork(
                R.drawable.sculpture7,
                "Divine Warrior with Multiple Arms",
                "A powerful deity carved with multiple arms holding weapons, symbolizing divine strength and protection. The intricate jewelry and attire highlight mastery of high-relief stone carving."
            ),

            Artwork(
                R.drawable.sculpture8,
                "Seated Goddess with Attendants",
                "A central goddess seated in majesty, surrounded by smaller attendant figures. The detailed ornaments and serene posture emphasize divine authority and worship tradition."
            ),

            Artwork(
                R.drawable.sculpture9,
                "Lord Vishnu in Dynamic Pose",
                "A depiction of Lord Vishnu standing gracefully, adorned with elaborate jewelry and symbolic objects. The carving reflects balance, preservation, and cosmic significance."
            ),

            Artwork(
                R.drawable.sculpture10,
                "Lord Ganesha in Ornate Form",
                "A richly decorated stone sculpture of Lord Ganesha, the elephant-headed deity of wisdom and prosperity. The multiple arms symbolize his divine powers."
            ),

            Artwork(
                R.drawable.sculpture11,
                "Warrior Goddess Durga",
                "A striking image of Goddess Durga in warrior form with weapons. This sculpture symbolizes courage, divine power, and victory of good over evil."
            ),

            Artwork(
                R.drawable.sculpture12,
                "Divine Ensemble with Floral Motifs",
                "A deity surrounded by attendants and intricate floral carvings, representing divine authority and connection with nature."
            ),

            Artwork(
                R.drawable.sculpture13,
                "Lord Ganesha in Blessing Pose",
                "A finely carved stone image of Lord Ganesha, symbolizing wisdom, prosperity, and removal of obstacles."
            ),

            Artwork(
                R.drawable.sculpture14,
                "Dynamic Multi-Armed Deity",
                "A powerful figure with multiple arms holding weapons, symbolizing protection and cosmic energy."
            ),

            Artwork(
                R.drawable.sculpture15,
                "Seated Goddess with Attendants",
                "A goddess seated gracefully surrounded by attendants, representing divine authority and harmony."
            ),

            Artwork(
                R.drawable.sculpture16,
                "Lord Vishnu in Ornate Form",
                "Lord Vishnu adorned with jewelry and symbols, representing preservation and balance in the universe."
            ),

            Artwork(
                R.drawable.sculpture17,
                "Warrior Goddess Durga",
                "Goddess Durga in warrior form symbolizing courage and protection against evil forces."
            ),

            Artwork(
                R.drawable.sculpture18,
                "Floral Motif with Deity Ensemble",
                "A temple carving combining deities and floral patterns symbolizing divine harmony with nature."
            ),

            Artwork(
                R.drawable.sculpture19,
                "Lord Ganesha in Ornate Form",
                "A detailed sculpture of Lord Ganesha representing wisdom, prosperity, and spiritual power."
            ),

            Artwork(
                R.drawable.sculpture20,
                "Divine Ensemble with Floral Motifs",
                "A sacred temple artwork showing deities surrounded by floral designs representing divine protection and tradition."
            )
        )

        artworkAdapter = ArtworkAdapter(artworkList) { artwork ->
            val intent = Intent(this, DetailsActivity::class.java)
            intent.putExtra("image", artwork.image)
            intent.putExtra("title", artwork.title)
            intent.putExtra("description", artwork.description)
            startActivity(intent)
        }

        recyclerView.layoutManager = GridLayoutManager(this, 2)
        recyclerView.setPadding(8, 8, 8, 8)
        recyclerView.clipToPadding = false

        recyclerView.adapter = artworkAdapter

        searchBox.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(s: Editable?) {
                artworkAdapter.filter(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }
}