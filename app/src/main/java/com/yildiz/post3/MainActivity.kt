package com.yildiz.post3

import android.content.Intent // PENTING: Import Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // ... (Deklarasi semua EditText, Button, dll.)
    private lateinit var etUsername: EditText
    private lateinit var etFullname: EditText
    private lateinit var etAge: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnSubmit: Button

    private var selectedGender: String? = "Laki-laki" // Default sesuai XML

    override fun onCreate(savedInstanceState: Bundle?) {
        // ... (Kode onCreate, ViewCompat setup, initializeViews, setupGenderGroup)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        setupGenderGroup()
        setupSubmitButton()
    }

    private fun initializeViews() {
        // Inisialisasi sesuai dengan XML
        etFullname = findViewById(R.id.et_full_name)
        etUsername = findViewById(R.id.et_username)
        etAge = findViewById(R.id.et_age)
        etEmail = findViewById(R.id.et_email)
        etPassword = findViewById(R.id.password_label)
        etConfirmPassword = findViewById(R.id.confir_passowrd_label)
        btnSubmit = findViewById(R.id.btn_submit)
    }

    private fun setupGenderGroup() {
        val radioGroup = findViewById<RadioGroup>(R.id.rg_jenis_kelamin)
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            selectedGender = when (checkedId) {
                R.id.rb_laki_laki -> "Laki-laki"
                R.id.rb_perempuan -> "Perempuan"
                else -> null
            }
        }
    }

    private fun setupSubmitButton() {
        btnSubmit.setOnClickListener {
            // Ambil semua data
            val fullName = etFullname.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val age = etAge.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

            // --- Lakukan Validasi ---
            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi.", Toast.LENGTH_SHORT).show()
            } else if (selectedGender == null) {
                Toast.makeText(this, "Silakan pilih Jenis Kelamin.", Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(this, "Password dan Konfirmasi Password tidak cocok.", Toast.LENGTH_SHORT).show()
            } else {
                // Semua data lengkap -> Kirim data dan pindah Activity

                // 1. Buat Intent baru ke ResultActivity
                val intent = Intent(this, ResultActivity::class.java)

                // 2. Masukkan data ke Intent
                intent.putExtra("EXTRA_FULL_NAME", fullName)
                intent.putExtra("EXTRA_USERNAME", username)
                intent.putExtra("EXTRA_AGE", age)
                intent.putExtra("EXTRA_EMAIL", email)
                intent.putExtra("EXTRA_GENDER", selectedGender)

                // 3. Jalankan Activity baru
                startActivity(intent)

                Toast.makeText(this, "Pendaftaran berhasil, menampilkan hasil.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}