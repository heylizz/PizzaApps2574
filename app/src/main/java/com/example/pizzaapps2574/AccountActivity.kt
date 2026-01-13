package com.example.pizzaapps2574

import android.Manifest
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.example.pizzaapps2574.client.RetrofitClient
import com.example.pizzaapps2574.response.account.LoginResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AccountActivity : AppCompatActivity() {

    private lateinit var inputNama: EditText
    private lateinit var inputEmail: EditText
    private lateinit var btnSave: Button
    private lateinit var btnLogout: Button
    private lateinit var iconCall: ImageButton
    private lateinit var iconWeb: ImageButton
    private lateinit var iconLocation: ImageButton
    private lateinit var notificationManager: NotificationManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_account)

        // 🔹 Permission notifikasi Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1
            )
        }

        notificationManager = getSystemService(NotificationManager::class.java)

        // 🔹 Init View
        inputNama = findViewById(R.id.inputNama)
        inputEmail = findViewById(R.id.inputEmail)
        btnSave = findViewById(R.id.btnSave)
        btnLogout = findViewById(R.id.btnLogout)
        iconCall = findViewById(R.id.iconCall)
        iconWeb = findViewById(R.id.iconWeb)
        iconLocation = findViewById(R.id.iconLocation)

        // 🔹 Ambil data dari SharedPreferences
        val prefs = getSharedPreferences("UserData", Context.MODE_PRIVATE)
        inputNama.setText(prefs.getString("name", ""))
        inputEmail.setText(prefs.getString("email", ""))

        // 🔹 Tombol Save (UPDATE KE SERVER)
        btnSave.setOnClickListener {

            RetrofitClient.instance.updateAccount(
                LoginActivity.username,
                inputNama.text.toString(),
                inputEmail.text.toString()
            ).enqueue(object : Callback<LoginResponse> {

                override fun onResponse(
                    call: Call<LoginResponse>,
                    response: Response<LoginResponse>
                ) {
                    if (response.isSuccessful && response.body()?.success == true) {

                        // Simpan ulang ke SharedPreferences
                        prefs.edit().apply {
                            putString("name", inputNama.text.toString())
                            putString("email", inputEmail.text.toString())
                            apply()
                        }

                        showSaveNotification()

                        Toast.makeText(
                            this@AccountActivity,
                            "Data akun berhasil diupdate ✅",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        Toast.makeText(
                            this@AccountActivity,
                            "Update gagal ❌",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                    Toast.makeText(
                        this@AccountActivity,
                        "Error: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }

        // 🔹 Logout
        btnLogout.setOnClickListener {
            prefs.edit().clear().apply()
            Toast.makeText(this, "Logout berhasil", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // 🔹 Icon tambahan
        iconCall.setOnClickListener {
            Toast.makeText(this, "Menghubungi developer...", Toast.LENGTH_SHORT).show()
        }

        iconWeb.setOnClickListener {
            Toast.makeText(this, "Membuka website developer...", Toast.LENGTH_SHORT).show()
        }

        iconLocation.setOnClickListener {
            Toast.makeText(this, "Menampilkan lokasi developer...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showSaveNotification() {
        val notification = NotificationCompat.Builder(this, BaseApplication.CHANNEL_1_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Perubahan Disimpan")
            .setContentText("Data akun kamu berhasil diperbarui.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1, notification)
    }
}
