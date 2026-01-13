package com.example.pizzaapps2574

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.pizzaapps2574.data.CartData
import com.example.pizzaapps2574.model.ReportData
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.*

class PaymentActivity : AppCompatActivity() {

    private lateinit var txtTotalPrice: TextView
    private lateinit var inputPayment: EditText
    private lateinit var txtChange: TextView
    private lateinit var btnFinish: Button

    private var totalPrice: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        txtTotalPrice = findViewById(R.id.txtTotalPrice)
        inputPayment = findViewById(R.id.inputPayment)
        txtChange = findViewById(R.id.txtChange)
        btnFinish = findViewById(R.id.btnFinish)

        // Ambil total dari TransactionFragment
        totalPrice = intent.getIntExtra("TOTAL_AMOUNT", 0)
        txtTotalPrice.text = "Rp %,d".format(totalPrice)

        btnFinish.setOnClickListener {
            val paymentText = inputPayment.text.toString().trim()

            if (paymentText.isEmpty()) {
                Toast.makeText(this, "Masukkan uang pembayaran!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val paymentMoney = paymentText.toIntOrNull()
            if (paymentMoney == null) {
                Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (paymentMoney < totalPrice) {
                Toast.makeText(this, "Uang kurang!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val change = paymentMoney - totalPrice
            txtChange.text = "Change Rp %,d".format(change)

            // 1. Simpan ke report lokal
            ReportData.addTransaction(totalPrice)

            // 2. Kirim ke database lewat API CI
            sendTransactionToServer()

            Toast.makeText(this, "Pembayaran berhasil & tersimpan!", Toast.LENGTH_SHORT).show()

            // 3. Kosongkan cart
            CartData.clearCart()

            // 4. Tutup halaman payment
            finish()
        }
    }

    private fun sendTransactionToServer() {
        val url = "http://192.168.243.118/rest_api2574/index.php/Sales/save"

        val noTransaksi = "TRX" + System.currentTimeMillis()
        val tanggal = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        val username = "admin" // nanti bisa dari login

        val itemsArray = JSONArray()

        for (item in CartData.cartList) {
            val obj = JSONObject()
            obj.put("id_makanan", item.id_makanan)
            obj.put("harga", item.price)
            obj.put("jumlah", item.quantity)
            itemsArray.put(obj)
        }

        val request = object : StringRequest(
            Method.POST, url,
            { response ->
                // sukses simpan ke server
                Toast.makeText(this, "Transaksi masuk database!", Toast.LENGTH_SHORT).show()
            },
            { error ->
                Toast.makeText(this, "Gagal simpan ke DB: ${error.message}", Toast.LENGTH_LONG).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["no_transaksi"] = noTransaksi
                params["tanggal"] = tanggal
                params["username"] = username
                params["items"] = itemsArray.toString()
                return params
            }
        }

        Volley.newRequestQueue(this).add(request)
    }
}
