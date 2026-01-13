package com.example.pizzaapps2574

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.pizzaapps2574.data.CartData
import com.example.pizzaapps2574.model.OrderItem
import com.example.pizzaapps2574.response.food.FoodResponse
import com.squareup.picasso.Picasso

class AdapterMenu(
    private val menuList: List<FoodResponse>
) : RecyclerView.Adapter<AdapterMenu.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgMenu: ImageView = itemView.findViewById(R.id.imgMenu)
        val txtNamaMenu: TextView = itemView.findViewById(R.id.txtNamaMenu)
        val txtHargaMenu: TextView = itemView.findViewById(R.id.txtHargaMenu)
        val btnAdd: Button = itemView.findViewById(R.id.btnAdd)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_layout_menu, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val menu = menuList[position]

        // ===== TEXT =====
        holder.txtNamaMenu.text = menu.food_name
        holder.txtHargaMenu.text = "Rp ${menu.food_price}"

        // ===== IMAGE =====
        Picasso.get()
            .load("http://192.168.243.118/rest_api2574/gambar/${menu.food_picture}")
            .placeholder(R.drawable.logo_pizza)
            .error(R.drawable.logo_pizza)
            .into(holder.imgMenu)

        // ===== ADD TO CART =====
        holder.btnAdd.setOnClickListener {
            val context = holder.itemView.context

            // Konversi dari FoodResponse ke OrderItem
            val idMakanan = menu.food_id.toIntOrNull() ?: 0
            val hargaInt = menu.food_price.toIntOrNull() ?: 0

            // Cek apakah item sudah ada di cart berdasarkan ID makanan
            val existingItem = CartData.cartList.find {
                it.id_makanan == idMakanan
            }

            if (existingItem != null) {
                existingItem.quantity += 1
                Toast.makeText(
                    context,
                    "Tambah 1 ${menu.food_name} ke keranjang 🛒",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                CartData.cartList.add(
                    OrderItem(
                        id_makanan = idMakanan,
                        name = menu.food_name,
                        price = hargaInt,
                        quantity = 1,
                        image = menu.food_picture
                    )
                )
                Toast.makeText(
                    context,
                    "${menu.food_name} ditambahkan ke keranjang 🛒",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun getItemCount(): Int = menuList.size
}
