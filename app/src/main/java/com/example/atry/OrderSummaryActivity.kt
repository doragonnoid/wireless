package com.example.atry

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class OrderSummaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_summary)

        val txt = findViewById<TextView>(R.id.txtSummary)
        val food = intent.getStringExtra("food")
        val drink = intent.getStringExtra("drink")

        txt.text = "Your Order:\nFood: $food\nDrink: $drink"
    }
}