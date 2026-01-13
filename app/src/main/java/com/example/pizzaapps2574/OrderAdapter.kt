package com.example.pizzaapps2574.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pizzaapps2574.R
import com.squareup.picasso.Picasso
import com.example.pizzaapps2574.model.OrderItem

class OrderAdapter(
    private val orderList: MutableList<OrderItem>,
    private val onQuantityChanged: () -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textNamaMenu: TextView = itemView.findViewById(R.id.textNamaMenu)
        val textHargaMenu: TextView = itemView.findViewById(R.id.textHargaMenu)
        val textQtyMenu: TextView = itemView.findViewById(R.id.textQtyMenu)
        val btnLess: ImageButton = itemView.findViewById(R.id.btnLess)
        val btnMore: ImageButton = itemView.findViewById(R.id.btnMore)
        val imageMenu: ImageView = itemView.findViewById(R.id.imageMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_layout_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val item = orderList[position]

        holder.textNamaMenu.text = item.name
        holder.textHargaMenu.text = "Rp %,d".format(item.price)
        holder.textQtyMenu.text = item.quantity.toString()

        Picasso.get()
            .load("http://192.168.189.118/rest_api2574/uploads/${item.image}")
            .into(holder.imageMenu)

        holder.btnLess.setOnClickListener {
            if (item.quantity > 1) {
                item.quantity--
                notifyItemChanged(position)
            } else {
                orderList.removeAt(position)
                notifyItemRemoved(position)
            }
            onQuantityChanged()
        }

        holder.btnMore.setOnClickListener {
            item.quantity++
            notifyItemChanged(position)
            onQuantityChanged()
        }
    }

    override fun getItemCount(): Int = orderList.size
}
