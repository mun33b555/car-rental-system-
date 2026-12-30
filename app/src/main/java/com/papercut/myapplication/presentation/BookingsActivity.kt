package com.papercut.myapplication.presentation

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.papercut.myapplication.databinding.ActivityBookingsBinding
import com.papercut.myapplication.presentation.adapters.BookingAdapter
import com.papercut.myapplication.presentation.viewmodels.BookingViewModel
import com.papercut.myapplication.utils.SessionManager

class BookingsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookingsBinding
    private val viewModel: BookingViewModel by viewModels()
    private lateinit var sessionManager: SessionManager
    private lateinit var bookingAdapter: BookingAdapter

    private var userId: Long = -1
    private var isAdmin: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sessionManager = SessionManager(this)
        val user = sessionManager.getUser()
        if (user != null) {
            userId = user.id
            isAdmin = user.role.equals("admin", ignoreCase = true)
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupRecyclerView()

        viewModel.bookings.observe(this) { bookings ->
            bookingAdapter.updateData(bookings)
        }

        viewModel.cancelResult.observe(this) { success ->
            if (success) {
                Toast.makeText(this, "Booking cancelled successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Failed to cancel booking", Toast.LENGTH_SHORT).show()
            }
        }

        if (userId != -1L) {
            viewModel.loadBookings(userId, isAdmin)
        }
    }

    private fun setupRecyclerView() {
        bookingAdapter = BookingAdapter(emptyList(), isAdmin) { bookingId ->
            viewModel.cancelBooking(bookingId, userId, isAdmin)
        }
        binding.rvBookings.apply {
            layoutManager = LinearLayoutManager(this@BookingsActivity)
            adapter = bookingAdapter
        }
    }

    override fun onResume() {
        super.onResume()
        if (userId != -1L) {
            viewModel.loadBookings(userId, isAdmin)
        }
    }
}
