package com.example.bai4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.bai4.R
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var txtWelcome: TextView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        auth = FirebaseAuth.getInstance()
        txtWelcome = findViewById(R.id.txtWelcome)
        btnLogout = findViewById(R.id.btnLogout)

        // Hiển thị email người dùng đang đăng nhập
        val currentUser = auth.currentUser
        if (currentUser != null) {
            txtWelcome.text = "Chào mừng, ${currentUser.email}"
        } else {
            txtWelcome.text = "Không có người dùng đăng nhập"
        }

        btnLogout.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, DangNhapActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
