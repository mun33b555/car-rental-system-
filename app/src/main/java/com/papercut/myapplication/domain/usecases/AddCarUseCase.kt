package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.Car

class AddCarUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(car: Car): Boolean {
        if (car.name.isBlank() || car.pricePerDay <= 0) return false
        return repository.addCar(car)
    }
}
