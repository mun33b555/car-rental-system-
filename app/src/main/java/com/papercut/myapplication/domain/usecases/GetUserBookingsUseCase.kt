package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.BookingWithCar

class GetUserBookingsUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(userId: Long, isAdmin: Boolean): List<BookingWithCar> {
        return if (isAdmin) {
            repository.getAllBookings()
        } else {
            repository.getBookingsForUser(userId)
        }
    }
}
