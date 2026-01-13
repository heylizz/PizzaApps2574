package com.example.pizzaapps2574.model

object ReportData {
    val reportList = mutableListOf<TransactionData>()

    fun addTransaction(amount: Int) {
        val code = "TRX-" + (reportList.size + 1).toString().padStart(4, '0')
        reportList.add(
            TransactionData(
                code = code,
                amount = amount
            )
        )
    }
}
