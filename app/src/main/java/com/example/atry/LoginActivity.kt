package com.example.atry
import android.content.Intent
import android.database.sqlite.SQLiteDatabase
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val db = DatabaseHelper(this).readableDatabase

        val email = findViewById<EditText>(R.id.inputEmail)
        val password = findViewById<EditText>(R.id.inputPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                arrayOf(email.text.toString(), password.text.toString())
            )

            if(cursor.moveToFirst()){
                startActivity(Intent(this, MenuActivity::class.java))
            } else {
                Toast.makeText(this,"Login gagal", Toast.LENGTH_LONG).show()
            }
        }
    }
}