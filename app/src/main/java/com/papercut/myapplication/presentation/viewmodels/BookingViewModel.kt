package com.papercut.myapplication.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.BookingWithCar
import com.papercut.myapplication.domain.usecases.CancelBookingUseCase
import com.papercut.myapplication.domain.usecases.GetUserBookingsUseCase

class BookingViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CarRentalRepository(application)
    private val getUserBookingsUseCase = GetUserBookingsUseCase(repository)
    private val cancelBookingUseCase = CancelBookingUseCase(repository)

    private val _bookings = MutableLiveData<List<BookingWithCar>>()
    val bookings: LiveData<List<BookingWithCar>> = _bookings

    private val _cancelResult = MutableLiveData<Boolean>()
    val cancelResult: LiveData<Boolean> = _cancelResult

    fun loadBookings(userId: Long, isAdmin: Boolean) {
        _bookings.value = getUserBookingsUseCase(userId, isAdmin)
    }

    fun cancelBooking(bookingId: Long, userId: Long, isAdmin: Boolean) {
        val success = cancelBookingUseCase(bookingId)
        _cancelResult.value = success
        if (success) {
            loadBookings(userId, isAdmin)
        }
    }
}
