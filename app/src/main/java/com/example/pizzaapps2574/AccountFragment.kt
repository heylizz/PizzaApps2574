package com.example.pizzaapps2574

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class AccountFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_account, container, false)

        val txtName = view.findViewById<TextView>(R.id.txtName)
        val txtEmail = view.findViewById<TextView>(R.id.txtEmail)
        val txtLevel = view.findViewById<TextView>(R.id.txtLevel)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        // Ambil data dari LoginActivity (pakai companion object)
        txtName.text = "Nama: ${LoginActivity.name}"
        txtEmail.text = "Email: ${LoginActivity.email}"
        txtLevel.text = "Level: ${LoginActivity.level}"

        // Aksi tombol logout
        btnLogout.setOnClickListener {
            val intent = Intent(requireContext(), LoginActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        return view
    }
}
