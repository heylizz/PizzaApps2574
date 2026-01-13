package com.example.pizzaapps2574

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.pizzaapps2574.model.TransactionData

import androidx.recyclerview.widget.RecyclerView

class ReportAdapter(private val transactions: List<TransactionData>) :
    RecyclerView.Adapter<ReportAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtCode: TextView = view.findViewById(R.id.txtTransactionCode)
        val txtAmount: TextView = view.findViewById(R.id.txtTransactionAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction_report, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val trx = transactions[position]
        holder.txtCode.text = trx.code
        holder.txtAmount.text = "Rp %,d".format(trx.amount)
    }

    override fun getItemCount(): Int = transactions.size
}
