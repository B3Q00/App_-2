package com.example.myapplication

import android.os.Bundle
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_order)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val deliveryToggleButton = findViewById<ToggleButton>(R.id.deliveryToggleButton)
        val pickupToggleButton = findViewById<ToggleButton>(R.id.pickupToggleButton)

        deliveryToggleButton.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                pickupToggleButton.isChecked = false
                deliveryToggleButton.setBackgroundResource(R.drawable.toggle_background_on)
                pickupToggleButton.setBackgroundResource(R.drawable.toggle_background_off)
                deliveryToggleButton.setTextColor(getColor(android.R.color.white))
                pickupToggleButton.setTextColor(getColor(android.R.color.black))
            }
        }

        pickupToggleButton.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                deliveryToggleButton.isChecked = false
                pickupToggleButton.setBackgroundResource(R.drawable.toggle_background_on)
                deliveryToggleButton.setBackgroundResource(R.drawable.toggle_background_off)
                pickupToggleButton.setTextColor(getColor(android.R.color.white))
                deliveryToggleButton.setTextColor(getColor(android.R.color.black))
            }
        }
    }
}