package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository

class BookCarUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(carId: Long, userId: Long, startDate: String, endDate: String, totalPrice: Double): Boolean {
        if (startDate.isBlank() || endDate.isBlank() || totalPrice <= 0) return false
        return repository.createBooking(carId, userId, startDate, endDate, totalPrice)
    }
}
