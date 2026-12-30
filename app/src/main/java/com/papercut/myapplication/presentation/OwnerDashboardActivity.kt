package com.papercut.myapplication.presentation

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.papercut.myapplication.databinding.ActivityOwnerDashboardBinding

class OwnerDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOwnerDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOwnerDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnAddFleetCar.setOnClickListener {
            startActivity(Intent(this, AddCarActivity::class.java))
        }

        binding.btnViewFleetBookings.setOnClickListener {
            startActivity(Intent(this, BookingsActivity::class.java))
        }
    }
}
