package com.papercut.myapplication.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.Car
import com.papercut.myapplication.domain.usecases.GetCarsUseCase

class CarCatalogViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CarRentalRepository(application)
    private val getCarsUseCase = GetCarsUseCase(repository)

    private val _cars = MutableLiveData<List<Car>>()
    val cars: LiveData<List<Car>> = _cars

    private var allCars = listOf<Car>()

    fun loadCars() {
        allCars = getCarsUseCase()
        _cars.value = allCars
    }

    fun filterCars(category: String, query: String) {
        val filtered = allCars.filter { car ->
            val matchesCategory = category == "All" || car.category.equals(category, ignoreCase = true)
            val matchesQuery = query.isBlank() || car.name.contains(query, ignoreCase = true) || car.description.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
        _cars.value = filtered
    }
}
