package com.papercut.myapplication.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.Car
import com.papercut.myapplication.domain.usecases.BookCarUseCase
import com.papercut.myapplication.domain.usecases.GetCarDetailsUseCase

class CarDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CarRentalRepository(application)
    private val getCarDetailsUseCase = GetCarDetailsUseCase(repository)
    private val bookCarUseCase = BookCarUseCase(repository)

    private val _car = MutableLiveData<Car?>()
    val car: LiveData<Car?> = _car

    private val _bookingResult = MutableLiveData<Boolean>()
    val bookingResult: LiveData<Boolean> = _bookingResult

    fun loadCar(carId: Long) {
        _car.value = getCarDetailsUseCase(carId)
    }

    fun bookCar(carId: Long, userId: Long, startDate: String, endDate: String, totalPrice: Double) {
        _bookingResult.value = bookCarUseCase(carId, userId, startDate, endDate, totalPrice)
    }
}
