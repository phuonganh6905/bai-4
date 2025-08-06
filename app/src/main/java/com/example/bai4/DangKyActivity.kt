package com.example.bai4
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.bai4.R
import com.google.firebase.auth.FirebaseAuth

class DangKyActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var edtTenDangNhap: EditText
    private lateinit var edtMail: EditText
    private lateinit var edtPass: EditText
    private lateinit var bttDangKy: Button
    private lateinit var txtDangNhap: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dang_ky)
        val txtDaCoTaiKhoan = findViewById<TextView>(R.id.txtDaCoTaiKhoan)
        txtDaCoTaiKhoan.setOnClickListener {
            startActivity(Intent(this, DangNhapActivity::class.java))
            finish()
        }


        auth = FirebaseAuth.getInstance()
        edtTenDangNhap = findViewById(R.id.edtTenDangNhap)
        edtMail = findViewById(R.id.edtMail)
        edtPass = findViewById(R.id.edtPass)
        bttDangKy = findViewById(R.id.bttDangKy)

        bttDangKy.setOnClickListener {
            val email = edtMail.text.toString().trim()
            val password = edtPass.text.toString().trim()
            val username = edtTenDangNhap.text.toString().trim()

            if (email.isEmpty() || password.isEmpty() || username.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            } else {
                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            Toast.makeText(this, "Đăng ký thành công", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this, DangNhapActivity::class.java))
                            finish()
                        } else {
                            Toast.makeText(this, "Đăng ký thất bại: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }

        // Nếu bạn thêm ID cho dòng "Bạn đã có tài khoản? Đăng nhập tại đây", có thể gắn sự kiện click tại đây
    }
}
