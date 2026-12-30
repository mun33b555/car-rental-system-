package com.papercut.myapplication.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.Car
import com.papercut.myapplication.domain.usecases.AddCarUseCase

class AdminViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CarRentalRepository(application)
    private val addCarUseCase = AddCarUseCase(repository)

    private val _addCarResult = MutableLiveData<Boolean>()
    val addCarResult: LiveData<Boolean> = _addCarResult

    fun addCar(car: Car) {
        _addCarResult.value = addCarUseCase(car)
    }
}
