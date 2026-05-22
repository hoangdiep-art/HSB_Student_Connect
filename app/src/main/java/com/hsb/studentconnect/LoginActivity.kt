package com.hsb.studentconnect

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Ánh xạ các thành phần từ XML sang Kotlin
        val edtStudentId = findViewById<EditText>(R.id.edt_student_id)
        val edtPassword = findViewById<EditText>(R.id.edt_password)
        val btnSignIn = findViewById<Button>(R.id.btn_sign_in_login)

        btnSignIn.setOnClickListener {
            // Lấy chữ người dùng nhập vào ô text
            val studentId = edtStudentId.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            // Kiểm tra xem người dùng có bỏ trống ô nào không
            if (studentId.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter your Student ID and Password!", Toast.LENGTH_SHORT).show()
            }
            // CÀI ĐẶT TÀI KHOẢN FAKE TẠI ĐÂY (Bồ thích đổi thành gì cũng được nhé)
            else if (studentId == "22080020" && password == "123456") {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()

                // Đăng nhập đúng thì cho vào màn hình chính
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()
            }
            // Nếu nhập bất kỳ tài khoản nào khác thì báo lỗi ngay
            else {
                Toast.makeText(this, "Invalid Student ID or Password!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}