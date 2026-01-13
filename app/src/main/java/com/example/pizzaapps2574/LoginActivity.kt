package com.example.pizzaapps2574

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pizzaapps2574.client.RetrofitClient
import com.example.pizzaapps2574.response.account.LoginResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    companion object {
        var username = ""
        var name = ""
        var level = ""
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

            if (inputUsername.isEmpty() || inputPassword.isEmpty()) {
                Toast.makeText(this, "Username dan Password wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            RetrofitClient.instance.login(inputUsername, inputPassword)
                .enqueue(object : Callback<LoginResponse> {

                    override fun onResponse(
                        call: Call<LoginResponse>,
                        response: Response<LoginResponse>
                    ) {

                        // ===== LOGCAT WAJIB =====
                        Log.d("LOGIN_RAW", response.raw().toString())
                        Log.d("LOGIN_BODY", response.body().toString())

                        if (response.isSuccessful && response.body()?.success == true) {

                            val data = response.body()?.data

                            username = data?.username ?: ""
                            name = data?.name ?: ""
                            level = data?.level ?: ""

                            val prefs = getSharedPreferences("UserData", Context.MODE_PRIVATE)
                            prefs.edit().apply {
                                putString("username", username)
                                putString("name", name)
                                putString("level", level)
                                apply()
                            }

                            Toast.makeText(
                                this@LoginActivity,
                                "Login Berhasil ✅",
                                Toast.LENGTH_SHORT
                            ).show()

                            startActivity(
                                Intent(this@LoginActivity, HomeActivity::class.java)
                            )
                            finish()

                        } else {
                            Toast.makeText(
                                this@LoginActivity,
                                "Login gagal ❌",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                        Log.e("LOGIN_ERROR", t.message.toString())
                        Toast.makeText(
                            this@LoginActivity,
                            "Error: ${t.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
    }
}
