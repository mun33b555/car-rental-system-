package com.papercut.myapplication.domain

data class User(
    val id: Long,
    val name: String,
    val email: String,
    val phone: String,
    val role: String // "customer", "owner", "driver", "admin"
)

data class Car(
    val id: Long,
    val name: String,
    val category: String, // "SUV", "Sedan", "Luxury", "Economy"
    val pricePerDay: Double,
    val seats: Int,
    val transmission: String, // "Automatic", "Manual"
    val fuelType: String, // "Gasoline", "Electric", "Hybrid"
    val description: String,
    val imageUrl: String,
    val isAvailable: Boolean
)

data class Booking(
    val id: Long,
    val carId: Long,
    val userId: Long,
    val startDate: String,
    val endDate: String,
    val totalPrice: Double,
    val status: String, // "Confirmed", "Cancelled", "Completed"
    val bookingDate: String
)

data class BookingWithCar(
    val booking: Booking,
    val car: Car,
    val userName: String
)

data class Owner(
    val id: Long,
    val name: String,
    val email: String,
    val phone: String,
    val rating: Double,
    val totalCars: Int,
    val earnings: Double,
    val status: String, // "Active", "Pending"
    val joinedDate: String
)

data class Driver(
    val id: Long,
    val name: String,
    val email: String,
    val phone: String,
    val licenseNumber: String,
    val experienceYears: Int,
    val rating: Double,
    val status: String, // "Available", "On Trip", "Off Duty"
    val earnings: Double,
    val assignedCarId: Long
)

data class Message(
    val id: Long,
    val senderId: Long,
    val senderName: String,
    val recipientId: Long,
    val messageText: String,
    val timestamp: String
)

data class Notification(
    val id: Long,
    val userId: Long,
    val title: String,
    val message: String,
    val timestamp: String,
    val isRead: Boolean
)

data class Favorite(
    val id: Long,
    val userId: Long,
    val carId: Long
)

data class Review(
    val id: Long,
    val carId: Long,
    val userId: Long,
    val userName: String,
    val rating: Float,
    val comment: String,
    val date: String
)
