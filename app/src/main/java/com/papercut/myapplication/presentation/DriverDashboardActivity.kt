package com.papercut.myapplication.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.papercut.myapplication.databinding.ActivityDriverDashboardBinding

class DriverDashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDriverDashboardBinding
    private var isAvailableState = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDriverDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnToggleAvailability.setOnClickListener {
            isAvailableState = !isAvailableState
            if (isAvailableState) {
                binding.tvDriverStatus.text = "Available"
                Toast.makeText(this, "Status updated to Available for Hire", Toast.LENGTH_SHORT).show()
            } else {
                binding.tvDriverStatus.text = "On Trip / Busy"
                Toast.makeText(this, "Status updated to On Trip", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnViewAssignments.setOnClickListener {
            Toast.makeText(this, "No active dispatch assignments at this time.", Toast.LENGTH_SHORT).show()
        }
    }
}
