package com.example.pizzaapps2574.data

import com.example.pizzaapps2574.model.OrderItem

object CartData {

    val cartList = arrayListOf<OrderItem>()

    fun addItem(item: OrderItem) {
        val existingItem = cartList.find { it.id_makanan == item.id_makanan }
        if (existingItem != null) {
            existingItem.quantity += item.quantity
        } else {
            cartList.add(item)
        }
    }

    fun removeItem(item: OrderItem) {
        cartList.remove(item)
    }

    fun clearCart() {
        cartList.clear()
    }

    fun getTotalPrice(): Int {
        return cartList.sumOf { it.price * it.quantity }
    }

    fun isEmpty(): Boolean {
        return cartList.isEmpty()
    }
}
