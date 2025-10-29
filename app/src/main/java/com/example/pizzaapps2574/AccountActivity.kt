package com.example.pizzaapps2574

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AccountActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_account)

        // Atur padding untuk sistem bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.account_layout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ambil referensi EditText
        val namaField = findViewById<EditText>(R.id.inputNama)
        val emailField = findViewById<EditText>(R.id.inputEmail)
        val passwordField = findViewById<EditText>(R.id.inputPassword)
        val levelField = findViewById<EditText>(R.id.inputLevel)

        // Tampilkan data dari LoginActivity (companion object)
        namaField.setText(LoginActivity.name)
        emailField.setText(LoginActivity.email)
        passwordField.setText(LoginActivity.password)
        levelField.setText(LoginActivity.level)

        // 🔸 Intent implisit - CALL
        val callBtn = findViewById<ImageButton>(R.id.iconCall)
        callBtn.setOnClickListener {
            val phoneNumber = "tel:081234567890" // ganti dengan nomor kamu
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = phoneNumber.toUri()
            startActivity(intent)
        }

        // 🔸 Intent implisit - WEBSITE
        val webBtn = findViewById<ImageButton>(R.id.iconWeb)
        webBtn.setOnClickListener {
            val url = "https://www.amikom.ac.id" // ganti URL sesuai keinginan
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = url.toUri()
            startActivity(intent)
        }

        // 🔸 Intent implisit - MAPS
        val mapsBtn = findViewById<ImageButton>(R.id.iconLocation)
        mapsBtn.setOnClickListener {
            val location = "geo:0,0?q=Universitas Amikom Yogyakarta".toUri() // bisa ubah lokasi
            val intent = Intent(Intent.ACTION_VIEW, location)
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }

        // 🔸 Tombol Save
        val saveBtn = findViewById<android.widget.Button>(R.id.btnSave)
        saveBtn.setOnClickListener {
            Toast.makeText(this, "Data berhasil disimpan ✅", Toast.LENGTH_SHORT).show()
        }
    }
}