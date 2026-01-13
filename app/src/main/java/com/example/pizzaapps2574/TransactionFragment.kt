package com.example.pizzaapps2574

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pizzaapps2574.adapter.OrderAdapter
import com.example.pizzaapps2574.data.CartData

class TransactionFragment : Fragment() {

    private lateinit var recyclerViewOrder: RecyclerView
    private lateinit var textSubTotal: TextView
    private lateinit var textTax: TextView
    private lateinit var textTotal: TextView
    private lateinit var btnPayNow: Button
    private lateinit var orderAdapter: OrderAdapter

    private val taxRate = 0.1 // 10%

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_transaction, container, false)

        recyclerViewOrder = view.findViewById(R.id.recyclerViewOrder)
        textSubTotal = view.findViewById(R.id.textSubTotal)
        textTax = view.findViewById(R.id.textTax)
        textTotal = view.findViewById(R.id.textTotal)
        btnPayNow = view.findViewById(R.id.btnPayNow)

        recyclerViewOrder.layoutManager = LinearLayoutManager(requireContext())
        orderAdapter = OrderAdapter(CartData.cartList) {
            updateTotal()
        }
        recyclerViewOrder.adapter = orderAdapter

        // ===== PAY NOW BUTTON =====
        btnPayNow.setOnClickListener {

            // Kalau keranjang kosong
            if (CartData.cartList.isEmpty()) {
                Toast.makeText(
                    requireContext(),
                    "Keranjang masih kosong!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val subtotal = CartData.cartList.sumOf { it.price * it.quantity }
            val tax = (subtotal * taxRate).toInt()
            val total = subtotal + tax

            Toast.makeText(
                requireContext(),
                "Total bayar: Rp $total",
                Toast.LENGTH_SHORT
            ).show()

            // Pindah ke halaman Payment
            val intent = Intent(requireContext(), PaymentActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", total)
            startActivity(intent)
        }

        updateTotal()
        return view
    }

    override fun onResume() {
        super.onResume()
        orderAdapter.notifyDataSetChanged()
        updateTotal()
    }

    private fun updateTotal() {
        val subtotal = CartData.cartList.sumOf { it.price * it.quantity }
        val tax = (subtotal * taxRate).toInt()
        val total = subtotal + tax

        textSubTotal.text = "Rp %,d".format(subtotal)
        textTax.text = "Rp %,d".format(tax)
        textTotal.text = "Rp %,d".format(total)
    }
}
