package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.Car

class GetCarDetailsUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(carId: Long): Car? {
        return repository.getCarById(carId)
    }
}
