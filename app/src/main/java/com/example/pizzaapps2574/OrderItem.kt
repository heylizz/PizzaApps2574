package com.example.pizzaapps2574.model

data class OrderItem(
    val id_makanan: Int,
    val name: String,
    val price: Int,
    var quantity: Int,
    val image: String
)

