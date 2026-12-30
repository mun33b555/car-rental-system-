package com.papercut.myapplication.presentation

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.papercut.myapplication.R
import com.papercut.myapplication.databinding.ActivityCarDetailBinding
import com.papercut.myapplication.domain.Car
import com.papercut.myapplication.presentation.viewmodels.CarDetailViewModel
import com.papercut.myapplication.utils.SessionManager
import java.text.SimpleDateFormat
import java.util.*

class CarDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCarDetailBinding
    private val viewModel: CarDetailViewModel by viewModels()
    private lateinit var sessionManager: SessionManager

    private var carId: Long = -1
    private var currentCar: Car? = null
    private var startDateStr: String = ""
    private var endDateStr: String = ""
    private var totalPrice: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCarDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        carId = intent.getLongExtra("car_id", -1)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupDatePickers()

        viewModel.car.observe(this) { car ->
            if (car != null) {
                currentCar = car
                bindCarDetails(car)
            }
        }

        viewModel.bookingResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Car booked successfully!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Booking failed. Please try again.", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBook.setOnClickListener {
            val user = sessionManager.getUser()
            if (user == null) {
                Toast.makeText(this, "Please sign in to book", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (startDateStr.isEmpty() || endDateStr.isEmpty()) {
                Toast.makeText(this, "Please select rental start and end dates", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.bookCar(carId, user.id, startDateStr, endDateStr, totalPrice)
        }

        if (carId != -1L) {
            viewModel.loadCar(carId)
        }
    }

    private fun bindCarDetails(car: Car) {
        binding.tvCarName.text = car.name
        binding.tvPrice.text = "$${car.pricePerDay}/day"
        binding.chipCategory.text = car.category
        binding.tvSeats.text = "Seats: ${car.seats}"
        binding.tvTransmission.text = "Transmission: ${car.transmission}"
        binding.tvFuel.text = "Fuel: ${car.fuelType}"
        binding.tvDescription.text = car.description

        Glide.with(this)
            .load(car.imageUrl)
            .placeholder(R.drawable.ic_car)
            .error(R.drawable.ic_car)
            .centerCrop()
            .into(binding.ivCarImage)

        if (car.isAvailable) {
            binding.chipAvailability.text = "Available"
            binding.chipAvailability.setChipBackgroundColorResource(R.color.success)
            binding.btnBook.isEnabled = true
        } else {
            binding.chipAvailability.text = "Rented"
            binding.chipAvailability.setChipBackgroundColorResource(R.color.error)
            binding.btnBook.isEnabled = false
        }
    }

    private fun setupDatePickers() {
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        binding.etStartDate.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    calendar.set(year, month, dayOfMonth)
                    startDateStr = dateFormat.format(calendar.time)
                    binding.etStartDate.setText(startDateStr)
                    calculatePrice()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        binding.etEndDate.setOnClickListener {
            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    calendar.set(year, month, dayOfMonth)
                    endDateStr = dateFormat.format(calendar.time)
                    binding.etEndDate.setText(endDateStr)
                    calculatePrice()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun calculatePrice() {
        if (startDateStr.isNotEmpty() && endDateStr.isNotEmpty() && currentCar != null) {
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            try {
                val start = dateFormat.parse(startDateStr)
                val end = dateFormat.parse(endDateStr)
                if (start != null && end != null) {
                    val diffTime = end.time - start.time
                    val diffDays = (diffTime / (1000 * 60 * 60 * 24)).toInt() + 1
                    if (diffDays > 0) {
                        totalPrice = diffDays * currentCar!!.pricePerDay
                        binding.tvTotalPrice.text = "$${String.format(Locale.getDefault(), "%.2f", totalPrice)}"
                    } else {
                        Toast.makeText(this, "End date must be after start date", Toast.LENGTH_SHORT).show()
                        totalPrice = 0.0
                        binding.tvTotalPrice.text = "$$0.00"
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
