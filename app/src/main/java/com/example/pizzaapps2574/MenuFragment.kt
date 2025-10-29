package com.example.pizzaapps2574

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerMenu)
        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)

        val dataMenu = listOf(
            MenuModel(R.drawable.logo_pizza, "Pizza Cheese", "Rp 25.000"),
            MenuModel(R.drawable.logo_pizza, "Pizza Pepperoni", "Rp 30.000"),
            MenuModel(R.drawable.logo_pizza, "Pizza Tuna", "Rp 35.000"),
            MenuModel(R.drawable.logo_pizza, "Pizza Meat Lovers", "Rp 40.000")
        )

        recyclerView.adapter = AdapterMenu(dataMenu)
    }
}
