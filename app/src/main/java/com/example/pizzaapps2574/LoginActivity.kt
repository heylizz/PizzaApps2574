package com.example.pizzaapps2574

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    companion object {
        var name = "Nurkholis Anwari"
        var email = "hlz123"
        var password = "hlz123"
        var level = "Cashier"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val usernameField = findViewById<EditText>(R.id.editTextText)
        val passwordField = findViewById<EditText>(R.id.editTextText1)
        val loginButton = findViewById<Button>(R.id.button2)

        loginButton.setOnClickListener {
            val inputUsername = usernameField.text.toString()
            val inputPassword = passwordField.text.toString()

            if (inputUsername == email && inputPassword == password) {
                Toast.makeText(this, "Login Berhasil ✅", Toast.LENGTH_SHORT).show()

                // ✅ Arahkan ke HomeActivity (yang berisi fragment)
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish() // supaya tidak bisa kembali ke halaman login
            } else {
                Toast.makeText(this, "Username atau Password salah ❌", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
