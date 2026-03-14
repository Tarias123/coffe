package com.example.myapplication

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val btnBack = findViewById<ImageButton>(R.id.btnBackSignUp)
        btnBack.setOnClickListener {
            finish()
        }

        val tvLoginRedirect = findViewById<TextView>(R.id.tvLoginRedirect)
        tvLoginRedirect.setOnClickListener {
            finish()
        }
    }
}