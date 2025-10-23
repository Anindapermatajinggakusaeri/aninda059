package com.aninda.aninda059

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegistrationResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration_result)

        val tvResult = findViewById<TextView>(R.id.tvResult)

        val fullName = intent.getStringExtra("fullName") ?: "—"
        val username = intent.getStringExtra("username") ?: "—"
        val age = intent.getStringExtra("age") ?: "—"
        val email = intent.getStringExtra("email") ?: "—"
        val gender = intent.getStringExtra("gender") ?: "—"

        val resultText = """
            Registration Result

            Nama Lengkap: $fullName
            Username: $username
            Umur: $age
            Email: $email
            Jenis Kelamin: $gender
        """.trimIndent()

        tvResult.text = resultText

        // debug cepat: tunjukkan keys yang datang (bisa dihapus nanti)
        val keys = intent.extras?.keySet()
        Toast.makeText(this, "Extras: $keys", Toast.LENGTH_SHORT).show()
    }
}
