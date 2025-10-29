package com.example.pizzaapps2574

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Ambil tombol dari layout
        val btnAccount: Button = findViewById(R.id.btnAccount)
        val btnMenu: Button = findViewById(R.id.btnMenu)
        val btnTransaction: Button = findViewById(R.id.btnTransaction)
        val btnReport: Button = findViewById(R.id.btnReport)

        // Tampilkan fragment pertama saat activity dibuka
        replaceFragment(AccountFragment())

        // Saat tombol Account diklik
        btnAccount.setOnClickListener {
            replaceFragment(AccountFragment())
        }

        // Saat tombol Menu diklik
        btnMenu.setOnClickListener {
            replaceFragment(MenuFragment())
        }

        // Saat tombol Transaction diklik
        btnTransaction.setOnClickListener {
            replaceFragment(TransactionFragment())
        }

        // Saat tombol Report diklik
        btnReport.setOnClickListener {
            replaceFragment(ReportFragment())
        }
    }

    // Fungsi untuk mengganti fragment di container
    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.fragmentContainerView, fragment)
        fragmentTransaction.commit()
    }
}
