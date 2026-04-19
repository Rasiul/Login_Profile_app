package com.example.loginprofileapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var etUsername: EditText
    lateinit var etPassword: EditText
    lateinit var btnLogin: Button
    lateinit var btnLogout: Button
    lateinit var tvForgot: TextView
    lateinit var progressBar: ProgressBar
    lateinit var profileCard: RelativeLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etUsername = findViewById(R.id.etUsername)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        btnLogout = findViewById(R.id.btnLogout)
        tvForgot = findViewById(R.id.tvForgot)
        progressBar = findViewById(R.id.progressBar)
        profileCard = findViewById(R.id.profileCard)


        btnLogin.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()

            if (user == "admin" && pass == "1234") {
                showLoading()
            } else {
                Toast.makeText(this, "Invalid Credentials", Toast.LENGTH_SHORT).show()
            }
        }


        tvForgot.setOnClickListener {
            Toast.makeText(this, "Password reset link sent to your email", Toast.LENGTH_SHORT).show()
        }


        btnLogout.setOnClickListener {
            showLoginForm()
        }
    }

    private fun showLoading() {
        progressBar.visibility = View.VISIBLE

        Handler(Looper.getMainLooper()).postDelayed({
            progressBar.visibility = View.GONE
            showProfile()
        }, 1500)
    }

    private fun showProfile() {
        profileCard.visibility = View.VISIBLE

        // Hide login form
        etUsername.visibility = View.GONE
        etPassword.visibility = View.GONE
        btnLogin.visibility = View.GONE
        tvForgot.visibility = View.GONE
    }

    private fun showLoginForm() {
        profileCard.visibility = View.GONE

        etUsername.visibility = View.VISIBLE
        etPassword.visibility = View.VISIBLE
        btnLogin.visibility = View.VISIBLE
        tvForgot.visibility = View.VISIBLE

        etUsername.text.clear()
        etPassword.text.clear()
    }
}
