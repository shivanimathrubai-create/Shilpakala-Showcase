package com.example.shilpakala1

data class Artwork(
    val image: Int,
    val title: String,
    val description: String,
    var isFavorite: Boolean = false
)
