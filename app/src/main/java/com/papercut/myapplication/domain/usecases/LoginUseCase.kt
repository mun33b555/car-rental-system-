package com.papercut.myapplication.domain.usecases

import com.papercut.myapplication.data.CarRentalRepository
import com.papercut.myapplication.domain.User

class LoginUseCase(private val repository: CarRentalRepository) {
    operator fun invoke(email: String, pass: String): User? {
        if (email.isBlank() || pass.isBlank()) return null
        return repository.loginUser(email.trim(), pass)
    }
}
