package com.example.bai4

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.bai4.R
import com.google.firebase.auth.FirebaseAuth

class DangNhapActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var edtMail: EditText
    private lateinit var edtPass: EditText
    private lateinit var bttDangNhap: Button
    private lateinit var txtDangKy: TextView
    private lateinit var txtQuenMk: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dang_nhap)

        auth = FirebaseAuth.getInstance()
        edtMail = findViewById(R.id.edtMail)
        edtPass = findViewById(R.id.edtPass)
        bttDangNhap = findViewById(R.id.bttDangNhap)
        txtDangKy = findViewById(R.id.txtDangKy)
        txtQuenMk = findViewById(R.id.txtQuenMk)

        bttDangNhap.setOnClickListener {
            val email = edtMail.text.toString().trim()
            val password = edtPass.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ email và mật khẩu", Toast.LENGTH_SHORT).show()
            } else {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show()
                            // Chuyển sang màn hình chính hoặc trang chủ
                        } else {
                            Toast.makeText(this, "Đăng nhập thất bại: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }

        txtDangKy.setOnClickListener {
            startActivity(Intent(this, DangKyActivity::class.java))
        }

        txtQuenMk.setOnClickListener {
            Toast.makeText(this, "Tính năng quên mật khẩu chưa triển khai", Toast.LENGTH_SHORT).show()
        }
    }
}
