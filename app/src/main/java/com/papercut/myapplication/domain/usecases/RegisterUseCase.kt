package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository

class RegisterUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(name: String, email: String, phone: String, pass: String): Boolean {
        if (name.isBlank() || email.isBlank() || phone.isBlank() || pass.isBlank()) return false
        return repository.registerUser(name.trim(), email.trim(), phone.trim(), pass)
    }
}
