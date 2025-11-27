package com.example.atry

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val spinner = findViewById<Spinner>(R.id.spinnerFood)
        val checkbox = findViewById<CheckBox>(R.id.checkboxDrink)
        val btn = findViewById<Button>(R.id.btnOrder)

        val foods = listOf("Nasi Goreng", "Mie Ayam", "Bakso")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, foods)
        spinner.adapter = adapter

        btn.setOnClickListener {
            val food = spinner.selectedItem.toString()
            val drink = if (checkbox.isChecked) "+ Drink" else "No Drink"

            val intent = Intent(this, OrderSummaryActivity::class.java)
            intent.putExtra("food", food)
            intent.putExtra("drink", drink)
            startActivity(intent)
        }
    }
}
