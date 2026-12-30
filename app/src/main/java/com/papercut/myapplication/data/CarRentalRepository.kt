package com.papercut.myapplication.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.papercut.myapplication.domain.*
import java.text.SimpleDateFormat
import java.util.*

class CarRentalRepository(context: Context) {
    private val dbHelper = CarRentalDbHelper(context)

    // User Operations
    fun loginUser(email: String, pass: String): User? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CarRentalDbHelper.TABLE_USERS,
            null,
            "email = ? AND password = ?",
            arrayOf(email, pass),
            null, null, null
        )
        return if (cursor.moveToFirst()) {
            val user = parseUser(cursor)
            cursor.close()
            user
        } else {
            cursor.close()
            null
        }
    }

    fun registerUser(name: String, email: String, phone: String, pass: String): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("email", email)
            put("phone", phone)
            put("password", pass)
            put("role", "customer")
        }
        val id = db.insert(CarRentalDbHelper.TABLE_USERS, null, values)
        return id != -1L
    }

    // Car Operations
    fun getAllCars(): List<Car> {
        val cars = mutableListOf<Car>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(CarRentalDbHelper.TABLE_CARS, null, null, null, null, null, null)
        if (cursor.moveToFirst()) {
            do {
                cars.add(parseCar(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return cars
    }

    fun getCarById(carId: Long): Car? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CarRentalDbHelper.TABLE_CARS,
            null,
            "id = ?",
            arrayOf(carId.toString()),
            null, null, null
        )
        return if (cursor.moveToFirst()) {
            val car = parseCar(cursor)
            cursor.close()
            car
        } else {
            cursor.close()
            null
        }
    }

    fun addCar(car: Car): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("name", car.name)
            put("category", car.category)
            put("pricePerDay", car.pricePerDay)
            put("seats", car.seats)
            put("transmission", car.transmission)
            put("fuelType", car.fuelType)
            put("description", car.description)
            put("imageUrl", car.imageUrl)
            put("isAvailable", if (car.isAvailable) 1 else 0)
        }
        val id = db.insert(CarRentalDbHelper.TABLE_CARS, null, values)
        return id != -1L
    }

    // Booking Operations
    fun createBooking(carId: Long, userId: Long, startDate: String, endDate: String, totalPrice: Double): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("carId", carId)
            put("userId", userId)
            put("startDate", startDate)
            put("endDate", endDate)
            put("totalPrice", totalPrice)
            put("status", "Confirmed")
            put("bookingDate", SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()))
        }
        val id = db.insert(CarRentalDbHelper.TABLE_BOOKINGS, null, values)
        return id != -1L
    }

    fun getBookingsForUser(userId: Long): List<BookingWithCar> {
        val list = mutableListOf<BookingWithCar>()
        val db = dbHelper.readableDatabase
        val query = """
            SELECT b.*, c.name as c_name, c.category as c_category, c.pricePerDay as c_price, 
                   c.seats as c_seats, c.transmission as c_trans, c.fuelType as c_fuel, 
                   c.description as c_desc, c.imageUrl as c_img, c.isAvailable as c_avail,
                   u.name as u_name
            FROM ${CarRentalDbHelper.TABLE_BOOKINGS} b
            JOIN ${CarRentalDbHelper.TABLE_CARS} c ON b.carId = c.id
            JOIN ${CarRentalDbHelper.TABLE_USERS} u ON b.userId = u.id
            WHERE b.userId = ?
            ORDER BY b.id DESC
        """
        val cursor = db.rawQuery(query, arrayOf(userId.toString()))
        if (cursor.moveToFirst()) {
            do {
                list.add(parseBookingWithCar(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun getAllBookings(): List<BookingWithCar> {
        val list = mutableListOf<BookingWithCar>()
        val db = dbHelper.readableDatabase
        val query = """
            SELECT b.*, c.name as c_name, c.category as c_category, c.pricePerDay as c_price, 
                   c.seats as c_seats, c.transmission as c_trans, c.fuelType as c_fuel, 
                   c.description as c_desc, c.imageUrl as c_img, c.isAvailable as c_avail,
                   u.name as u_name
            FROM ${CarRentalDbHelper.TABLE_BOOKINGS} b
            JOIN ${CarRentalDbHelper.TABLE_CARS} c ON b.carId = c.id
            JOIN ${CarRentalDbHelper.TABLE_USERS} u ON b.userId = u.id
            ORDER BY b.id DESC
        """
        val cursor = db.rawQuery(query, null)
        if (cursor.moveToFirst()) {
            do {
                list.add(parseBookingWithCar(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun cancelBooking(bookingId: Long): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("status", "Cancelled")
        }
        val rows = db.update(CarRentalDbHelper.TABLE_BOOKINGS, values, "id = ?", arrayOf(bookingId.toString()))
        return rows > 0
    }

    // Owner Operations
    fun getAllOwners(): List<Owner> {
        val list = mutableListOf<Owner>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(CarRentalDbHelper.TABLE_OWNERS, null, null, null, null, null, null)
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Owner(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                        name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                        phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                        rating = cursor.getDouble(cursor.getColumnIndexOrThrow("rating")),
                        totalCars = cursor.getInt(cursor.getColumnIndexOrThrow("totalCars")),
                        earnings = cursor.getDouble(cursor.getColumnIndexOrThrow("earnings")),
                        status = cursor.getString(cursor.getColumnIndexOrThrow("status")),
                        joinedDate = cursor.getString(cursor.getColumnIndexOrThrow("joinedDate"))
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    // Driver Operations
    fun getAllDrivers(): List<Driver> {
        val list = mutableListOf<Driver>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(CarRentalDbHelper.TABLE_DRIVERS, null, null, null, null, null, null)
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Driver(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                        name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
                        phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                        licenseNumber = cursor.getString(cursor.getColumnIndexOrThrow("licenseNumber")),
                        experienceYears = cursor.getInt(cursor.getColumnIndexOrThrow("experienceYears")),
                        rating = cursor.getDouble(cursor.getColumnIndexOrThrow("rating")),
                        status = cursor.getString(cursor.getColumnIndexOrThrow("status")),
                        earnings = cursor.getDouble(cursor.getColumnIndexOrThrow("earnings")),
                        assignedCarId = cursor.getLong(cursor.getColumnIndexOrThrow("assignedCarId"))
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun updateDriverStatus(driverId: Long, status: String): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply { put("status", status) }
        val rows = db.update(CarRentalDbHelper.TABLE_DRIVERS, values, "id = ?", arrayOf(driverId.toString()))
        return rows > 0
    }

    // Message Operations
    fun getMessagesForUser(userId: Long): List<Message> {
        val list = mutableListOf<Message>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CarRentalDbHelper.TABLE_MESSAGES,
            null,
            "senderId = ? OR recipientId = ?",
            arrayOf(userId.toString(), userId.toString()),
            null, null, "id DESC"
        )
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Message(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                        senderId = cursor.getLong(cursor.getColumnIndexOrThrow("senderId")),
                        senderName = cursor.getString(cursor.getColumnIndexOrThrow("senderName")),
                        recipientId = cursor.getLong(cursor.getColumnIndexOrThrow("recipientId")),
                        messageText = cursor.getString(cursor.getColumnIndexOrThrow("messageText")),
                        timestamp = cursor.getString(cursor.getColumnIndexOrThrow("timestamp"))
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun sendMessage(senderId: Long, senderName: String, recipientId: Long, text: String): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("senderId", senderId)
            put("senderName", senderName)
            put("recipientId", recipientId)
            put("messageText", text)
            put("timestamp", SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date()))
        }
        val id = db.insert(CarRentalDbHelper.TABLE_MESSAGES, null, values)
        return id != -1L
    }

    // Notification Operations
    fun getNotificationsForUser(userId: Long): List<Notification> {
        val list = mutableListOf<Notification>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CarRentalDbHelper.TABLE_NOTIFICATIONS,
            null,
            "userId = ?",
            arrayOf(userId.toString()),
            null, null, "id DESC"
        )
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Notification(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                        userId = cursor.getLong(cursor.getColumnIndexOrThrow("userId")),
                        title = cursor.getString(cursor.getColumnIndexOrThrow("title")),
                        message = cursor.getString(cursor.getColumnIndexOrThrow("message")),
                        timestamp = cursor.getString(cursor.getColumnIndexOrThrow("timestamp")),
                        isRead = cursor.getInt(cursor.getColumnIndexOrThrow("isRead")) == 1
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun markNotificationRead(id: Long): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply { put("isRead", 1) }
        val rows = db.update(CarRentalDbHelper.TABLE_NOTIFICATIONS, values, "id = ?", arrayOf(id.toString()))
        return rows > 0
    }

    // Favorite Operations
    fun getFavoritesForUser(userId: Long): List<Car> {
        val cars = mutableListOf<Car>()
        val db = dbHelper.readableDatabase
        val query = """
            SELECT c.* FROM ${CarRentalDbHelper.TABLE_CARS} c
            JOIN ${CarRentalDbHelper.TABLE_FAVORITES} f ON c.id = f.carId
            WHERE f.userId = ?
        """
        val cursor = db.rawQuery(query, arrayOf(userId.toString()))
        if (cursor.moveToFirst()) {
            do {
                cars.add(parseCar(cursor))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return cars
    }

    fun isFavorite(userId: Long, carId: Long): Boolean {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CarRentalDbHelper.TABLE_FAVORITES,
            null,
            "userId = ? AND carId = ?",
            arrayOf(userId.toString(), carId.toString()),
            null, null, null
        )
        val exists = cursor.moveToFirst()
        cursor.close()
        return exists
    }

    fun addFavorite(userId: Long, carId: Long): Boolean {
        if (isFavorite(userId, carId)) return true
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("userId", userId)
            put("carId", carId)
        }
        val id = db.insert(CarRentalDbHelper.TABLE_FAVORITES, null, values)
        return id != -1L
    }

    fun removeFavorite(userId: Long, carId: Long): Boolean {
        val db = dbHelper.writableDatabase
        val rows = db.delete(CarRentalDbHelper.TABLE_FAVORITES, "userId = ? AND carId = ?", arrayOf(userId.toString(), carId.toString()))
        return rows > 0
    }

    // Review Operations
    fun getReviewsForCar(carId: Long): List<Review> {
        val list = mutableListOf<Review>()
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            CarRentalDbHelper.TABLE_REVIEWS,
            null,
            "carId = ?",
            arrayOf(carId.toString()),
            null, null, "id DESC"
        )
        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Review(
                        id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                        carId = cursor.getLong(cursor.getColumnIndexOrThrow("carId")),
                        userId = cursor.getLong(cursor.getColumnIndexOrThrow("userId")),
                        userName = cursor.getString(cursor.getColumnIndexOrThrow("userName")),
                        rating = cursor.getFloat(cursor.getColumnIndexOrThrow("rating")),
                        comment = cursor.getString(cursor.getColumnIndexOrThrow("comment")),
                        date = cursor.getString(cursor.getColumnIndexOrThrow("date"))
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    fun addReview(carId: Long, userId: Long, userName: String, rating: Float, comment: String): Boolean {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put("carId", carId)
            put("userId", userId)
            put("userName", userName)
            put("rating", rating)
            put("comment", comment)
            put("date", SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()))
        }
        val id = db.insert(CarRentalDbHelper.TABLE_REVIEWS, null, values)
        return id != -1L
    }

    private fun parseUser(cursor: Cursor): User {
        return User(
            id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
            name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
            email = cursor.getString(cursor.getColumnIndexOrThrow("email")),
            phone = cursor.getString(cursor.getColumnIndexOrThrow("phone")),
            role = cursor.getString(cursor.getColumnIndexOrThrow("role"))
        )
    }

    private fun parseCar(cursor: Cursor): Car {
        return Car(
            id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
            name = cursor.getString(cursor.getColumnIndexOrThrow("name")),
            category = cursor.getString(cursor.getColumnIndexOrThrow("category")),
            pricePerDay = cursor.getDouble(cursor.getColumnIndexOrThrow("pricePerDay")),
            seats = cursor.getInt(cursor.getColumnIndexOrThrow("seats")),
            transmission = cursor.getString(cursor.getColumnIndexOrThrow("transmission")),
            fuelType = cursor.getString(cursor.getColumnIndexOrThrow("fuelType")),
            description = cursor.getString(cursor.getColumnIndexOrThrow("description")),
            imageUrl = cursor.getString(cursor.getColumnIndexOrThrow("imageUrl")),
            isAvailable = cursor.getInt(cursor.getColumnIndexOrThrow("isAvailable")) == 1
        )
    }

    private fun parseBookingWithCar(cursor: Cursor): BookingWithCar {
        val booking = Booking(
            id = cursor.getLong(cursor.getColumnIndexOrThrow("id")),
            carId = cursor.getLong(cursor.getColumnIndexOrThrow("carId")),
            userId = cursor.getLong(cursor.getColumnIndexOrThrow("userId")),
            startDate = cursor.getString(cursor.getColumnIndexOrThrow("startDate")),
            endDate = cursor.getString(cursor.getColumnIndexOrThrow("endDate")),
            totalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow("totalPrice")),
            status = cursor.getString(cursor.getColumnIndexOrThrow("status")),
            bookingDate = cursor.getString(cursor.getColumnIndexOrThrow("bookingDate"))
        )
        val car = Car(
            id = cursor.getLong(cursor.getColumnIndexOrThrow("carId")),
            name = cursor.getString(cursor.getColumnIndexOrThrow("c_name")),
            category = cursor.getString(cursor.getColumnIndexOrThrow("c_category")),
            pricePerDay = cursor.getDouble(cursor.getColumnIndexOrThrow("c_price")),
            seats = cursor.getInt(cursor.getColumnIndexOrThrow("c_seats")),
            transmission = cursor.getString(cursor.getColumnIndexOrThrow("c_trans")),
            fuelType = cursor.getString(cursor.getColumnIndexOrThrow("c_fuel")),
            description = cursor.getString(cursor.getColumnIndexOrThrow("c_desc")),
            imageUrl = cursor.getString(cursor.getColumnIndexOrThrow("c_img")),
            isAvailable = cursor.getInt(cursor.getColumnIndexOrThrow("c_avail")) == 1
        )
        val userName = cursor.getString(cursor.getColumnIndexOrThrow("u_name"))
        return BookingWithCar(booking, car, userName)
    }
}
