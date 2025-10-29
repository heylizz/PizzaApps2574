package com.example.pizzaapps2574

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TransactionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_transaction, container, false)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerTransaction)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Gunakan AdapterMenu untuk menampilkan isi keranjang
        recyclerView.adapter = AdapterMenu(CartData.cartList)

        return view
    }

    override fun onResume() {
        super.onResume()
        // Saat kembali ke fragment ini, tampilkan isi terbaru
        view?.findViewById<RecyclerView>(R.id.recyclerTransaction)?.adapter =
            AdapterMenu(CartData.cartList)
    }
}
