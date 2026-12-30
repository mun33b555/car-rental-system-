package com.papercut.myapplication.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.papercut.myapplication.databinding.ActivityAddCarBinding
import com.papercut.myapplication.domain.Car
import com.papercut.myapplication.presentation.viewmodels.AdminViewModel

class AddCarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddCarBinding
    private val viewModel: AdminViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddCarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        viewModel.addCarResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Car added successfully!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Failed to add car", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnSaveCar.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val category = binding.etCategory.text.toString().trim()
            val priceStr = binding.etPricePerDay.text.toString().trim()
            val seatsStr = binding.etSeats.text.toString().trim()
            val transmission = binding.etTransmission.text.toString().trim()
            val fuelType = binding.etFuelType.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()

            if (name.isEmpty() || category.isEmpty() || priceStr.isEmpty() || seatsStr.isEmpty() ||
                transmission.isEmpty() || fuelType.isEmpty() || description.isEmpty()
            ) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val pricePerDay = priceStr.toDoubleOrNull() ?: 0.0
            val seats = seatsStr.toIntOrNull() ?: 4

            val car = Car(
                id = 0,
                name = name,
                category = category,
                pricePerDay = pricePerDay,
                seats = seats,
                transmission = transmission,
                fuelType = fuelType,
                description = description,
                imageUrl = "car_default",
                isAvailable = true
            )

            viewModel.addCar(car)
        }
    }
}
