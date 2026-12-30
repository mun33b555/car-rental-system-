package com.papercut.myapplication.presentation

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.databinding.ActivityAdminBinding
import com.papercut.myapplication.domain.Car

class AdminActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminBinding
    private lateinit var repository: CarRentalRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repository = CarRentalRepository(this)

        binding.btnAddCar.setOnClickListener {
            val name = binding.etCarName.text.toString().trim()
            val category = binding.etCategory.text.toString().trim()
            val priceStr = binding.etPrice.text.toString().trim()
            val seatsStr = binding.etSeats.text.toString().trim()
            val transmission = binding.etTransmission.text.toString().trim()
            val fuel = binding.etFuel.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()

            if (name.isEmpty() || category.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val car = Car(
                id = 0,
                name = name,
                category = category,
                pricePerDay = priceStr.toDoubleOrNull() ?: 100.0,
                seats = seatsStr.toIntOrNull() ?: 5,
                transmission = if (transmission.isEmpty()) "Automatic" else transmission,
                fuelType = if (fuel.isEmpty()) "Gasoline" else fuel,
                description = if (description.isEmpty()) "Commercial grade luxury rental." else description,
                imageUrl = "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=800",
                isAvailable = true
            )

            val success = repository.addCar(car)
            if (success) {
                Toast.makeText(this, "Car added successfully by Admin!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Failed to add car", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnViewAllBookings.setOnClickListener {
            startActivity(Intent(this, BookingsActivity::class.java))
        }
    }
}
