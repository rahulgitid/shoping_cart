package com.example.shopingcart.data.model

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String = "",
    var quantity: Int = 0,
    var isAddedToCart: Boolean = false
)