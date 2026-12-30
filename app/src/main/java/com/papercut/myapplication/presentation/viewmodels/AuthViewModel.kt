package com.papercut.myapplication.presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.User
import com.papercut.myapplication.domain.usecases.LoginUseCase
import com.papercut.myapplication.domain.usecases.RegisterUseCase

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CarRentalRepository(application)
    private val loginUseCase = LoginUseCase(repository)
    private val registerUseCase = RegisterUseCase(repository)

    private val _loginResult = MutableLiveData<User?>()
    val loginResult: LiveData<User?> = _loginResult

    private val _registerResult = MutableLiveData<Boolean>()
    val registerResult: LiveData<Boolean> = _registerResult

    fun login(email: String, pass: String) {
        _loginResult.value = loginUseCase(email, pass)
    }

    fun register(name: String, email: String, phone: String, pass: String) {
        _registerResult.value = registerUseCase(name, email, phone, pass)
    }
}
