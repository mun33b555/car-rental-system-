package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository

class CancelBookingUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(bookingId: Long): Boolean {
        return repository.cancelBooking(bookingId)
    }
}
