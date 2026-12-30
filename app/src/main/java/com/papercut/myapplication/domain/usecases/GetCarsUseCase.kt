package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.Car

class GetCarsUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(): List<Car> {
        return repository.getAllCars()
    }
}
