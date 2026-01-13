package com.example.pizzaapps2574

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pizzaapps2574.model.ReportData

class ReportFragment : Fragment() {

    private lateinit var recyclerReport: RecyclerView
    private lateinit var txtTotalTransaction: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_report, container, false)

        recyclerReport = view.findViewById(R.id.recyclerReport)
        txtTotalTransaction = view.findViewById(R.id.txtTotalTransaction)

        recyclerReport.layoutManager = LinearLayoutManager(requireContext())
        recyclerReport.adapter = ReportAdapter(ReportData.reportList)

        updateTotal()
        return view
    }

    override fun onResume() {
        super.onResume()
        recyclerReport.adapter?.notifyDataSetChanged()
        updateTotal()
    }

    private fun updateTotal() {
        val total = ReportData.reportList.sumOf { it.amount }
        txtTotalTransaction.text = "Rp %,d".format(total)
    }
}
