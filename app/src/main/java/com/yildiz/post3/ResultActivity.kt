package com.yildiz.post3

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result) // Pastikan menggunakan layout yang baru

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvFullName = findViewById<TextView>(R.id.tv_result_full_name)
        val tvUsername = findViewById<TextView>(R.id.tv_result_username)
        val tvAge = findViewById<TextView>(R.id.tv_result_age)
        val tvEmail = findViewById<TextView>(R.id.tv_result_email)
        val tvGender = findViewById<TextView>(R.id.tv_result_gender)
        val btnBack = findViewById<Button>(R.id.btn_back)

        // Ambil data dari Intent
        val fullName = intent.getStringExtra("EXTRA_FULL_NAME")
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val age = intent.getStringExtra("EXTRA_AGE")
        val email = intent.getStringExtra("EXTRA_EMAIL")
        val gender = intent.getStringExtra("EXTRA_GENDER")

        // Tampilkan data ke TextView
        tvFullName.text = "Full Name: $fullName"
        tvUsername.text = "Username: $username"
        tvAge.text = "Age: $age"
        tvEmail.text = "Email: $email"
        tvGender.text = "Gender: $gender"

        // Tombol Kembali
        btnBack.setOnClickListener {
            finish() // Menutup ResultActivity dan kembali ke MainActivity
        }
    }
}