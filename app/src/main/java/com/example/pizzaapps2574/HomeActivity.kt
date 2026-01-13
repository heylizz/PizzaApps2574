package com.example.pizzaapps2574

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fragmentContainerView)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Tombol menu bawah
        val btnAccount = findViewById<Button>(R.id.btnAccount)
        val btnMenu = findViewById<Button>(R.id.btnMenu)
        val btnTransaction = findViewById<Button>(R.id.btnTransaction)
        val btnReport = findViewById<Button>(R.id.btnReport)

        // Default fragment pertama
        replaceFragment(MenuFragment())

        btnMenu.setOnClickListener {
            replaceFragment(MenuFragment())
        }

        btnTransaction.setOnClickListener {
            replaceFragment(TransactionFragment())
        }

        btnReport.setOnClickListener {
            replaceFragment(ReportFragment())
        }

        btnAccount.setOnClickListener {
            // 👉 Ganti ke Activity Account
            val intent = Intent(this, AccountActivity::class.java)
            startActivity(intent)
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.fragmentContainerView, fragment)
        fragmentTransaction.commit()
    }
}
