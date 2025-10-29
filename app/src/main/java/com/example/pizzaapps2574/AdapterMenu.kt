package com.example.pizzaapps2574

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class AdapterMenu(private val menuList: List<MenuModel>) :
    RecyclerView.Adapter<AdapterMenu.ViewHolder>() {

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
        holder.imgMenu.setImageResource(menu.gambar)
        holder.txtNamaMenu.text = menu.nama
        holder.txtHargaMenu.text = menu.harga

        // 👉 Saat tombol Add ditekan
        holder.btnAdd.setOnClickListener {
            CartData.cartList.add(menu)
            Toast.makeText(
                holder.itemView.context,
                "${menu.nama} dimasukkan ke keranjang 🛒",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = menuList.size
}
