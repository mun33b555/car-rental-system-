package com.papercut.myapplication.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.papercut.myapplication.domain.Car
import java.text.SimpleDateFormat
import java.util.*

class CarRentalDbHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "car_rental.db"
        private const val DATABASE_VERSION = 3

        const val TABLE_USERS = "users"
        const val TABLE_CARS = "cars"
        const val TABLE_BOOKINGS = "bookings"
        const val TABLE_OWNERS = "owners"
        const val TABLE_DRIVERS = "drivers"
        const val TABLE_MESSAGES = "messages"
        const val TABLE_NOTIFICATIONS = "notifications"
        const val TABLE_FAVORITES = "favorites"
        const val TABLE_REVIEWS = "reviews"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUsersTable = """
            CREATE TABLE $TABLE_USERS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                email TEXT UNIQUE NOT NULL,
                phone TEXT NOT NULL,
                password TEXT NOT NULL,
                role TEXT NOT NULL
            )
        """

        val createCarsTable = """
            CREATE TABLE $TABLE_CARS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                category TEXT NOT NULL,
                pricePerDay REAL NOT NULL,
                seats INTEGER NOT NULL,
                transmission TEXT NOT NULL,
                fuelType TEXT NOT NULL,
                description TEXT NOT NULL,
                imageUrl TEXT NOT NULL,
                isAvailable INTEGER NOT NULL
            )
        """

        val createBookingsTable = """
            CREATE TABLE $TABLE_BOOKINGS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                carId INTEGER NOT NULL,
                userId INTEGER NOT NULL,
                startDate TEXT NOT NULL,
                endDate TEXT NOT NULL,
                totalPrice REAL NOT NULL,
                status TEXT NOT NULL,
                bookingDate TEXT NOT NULL,
                FOREIGN KEY(carId) REFERENCES $TABLE_CARS(id),
                FOREIGN KEY(userId) REFERENCES $TABLE_USERS(id)
            )
        """

        val createOwnersTable = """
            CREATE TABLE $TABLE_OWNERS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                email TEXT NOT NULL,
                phone TEXT NOT NULL,
                rating REAL NOT NULL,
                totalCars INTEGER NOT NULL,
                earnings REAL NOT NULL,
                status TEXT NOT NULL,
                joinedDate TEXT NOT NULL
            )
        """

        val createDriversTable = """
            CREATE TABLE $TABLE_DRIVERS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                email TEXT NOT NULL,
                phone TEXT NOT NULL,
                licenseNumber TEXT NOT NULL,
                experienceYears INTEGER NOT NULL,
                rating REAL NOT NULL,
                status TEXT NOT NULL,
                earnings REAL NOT NULL,
                assignedCarId INTEGER NOT NULL
            )
        """

        val createMessagesTable = """
            CREATE TABLE $TABLE_MESSAGES (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                senderId INTEGER NOT NULL,
                senderName TEXT NOT NULL,
                recipientId INTEGER NOT NULL,
                messageText TEXT NOT NULL,
                timestamp TEXT NOT NULL
            )
        """

        val createNotificationsTable = """
            CREATE TABLE $TABLE_NOTIFICATIONS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                userId INTEGER NOT NULL,
                title TEXT NOT NULL,
                message TEXT NOT NULL,
                timestamp TEXT NOT NULL,
                isRead INTEGER NOT NULL
            )
        """

        val createFavoritesTable = """
            CREATE TABLE $TABLE_FAVORITES (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                userId INTEGER NOT NULL,
                carId INTEGER NOT NULL
            )
        """

        val createReviewsTable = """
            CREATE TABLE $TABLE_REVIEWS (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                carId INTEGER NOT NULL,
                userId INTEGER NOT NULL,
                userName TEXT NOT NULL,
                rating REAL NOT NULL,
                comment TEXT NOT NULL,
                date TEXT NOT NULL
            )
        """

        db.execSQL(createUsersTable)
        db.execSQL(createCarsTable)
        db.execSQL(createBookingsTable)
        db.execSQL(createOwnersTable)
        db.execSQL(createDriversTable)
        db.execSQL(createMessagesTable)
        db.execSQL(createNotificationsTable)
        db.execSQL(createFavoritesTable)
        db.execSQL(createReviewsTable)

        seedInitialData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_REVIEWS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_FAVORITES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NOTIFICATIONS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_MESSAGES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_DRIVERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_OWNERS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_BOOKINGS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CARS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    private fun seedInitialData(db: SQLiteDatabase) {
        // Seed Default Users
        val adminValues = ContentValues().apply {
            put("name", "System Admin")
            put("email", "admin@carrental.com")
            put("phone", "555-0100")
            put("password", "admin123")
            put("role", "admin")
        }
        db.insert(TABLE_USERS, null, adminValues)

        val customerValues = ContentValues().apply {
            put("name", "John Doe")
            put("email", "john@example.com")
            put("phone", "555-0199")
            put("password", "password123")
            put("role", "customer")
        }
        db.insert(TABLE_USERS, null, customerValues)

        val ownerUserValues = ContentValues().apply {
            put("name", "Sarah Jenkins")
            put("email", "sarah@owner.com")
            put("phone", "555-0155")
            put("password", "password123")
            put("role", "owner")
        }
        db.insert(TABLE_USERS, null, ownerUserValues)

        val driverUserValues = ContentValues().apply {
            put("name", "Michael Vance")
            put("email", "michael@driver.com")
            put("phone", "555-0177")
            put("password", "password123")
            put("role", "driver")
        }
        db.insert(TABLE_USERS, null, driverUserValues)

        // Seed Cars with Real Unsplash Images for Mercedes-Benz, BMW, Audi, Toyota, Honda, Tesla, Porsche, Ford Mustang, Jeep Wrangler, and Range Rover
        val cars = listOf(
            Car(0, "Mercedes-Benz S-Class", "Luxury", 220.0, 5, "Automatic", "Gasoline", "The pinnacle of automotive luxury and technological sophistication.", "https://images.unsplash.com/photo-1618843479313-40f8afb4b4d8?w=800", true),
            Car(0, "BMW X5 M-Sport", "SUV", 165.0, 7, "Automatic", "Hybrid", "Dynamic luxury SUV with M-Sport styling and unmatched highway presence.", "https://images.unsplash.com/photo-1555215695-3004980ad54e?w=800", true),
            Car(0, "Audi RS6 Avant", "Luxury", 210.0, 5, "Automatic", "Gasoline", "High-performance station wagon combining blistering sports car speed with elite utility.", "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?w=800", true),
            Car(0, "Tesla Model S Plaid", "Luxury", 195.0, 5, "Automatic", "Electric", "Record-breaking all-electric luxury sedan with tri-motor AWD and futuristic yoke steering.", "https://images.unsplash.com/photo-1536700503339-1e4b06520771?w=800", true),
            Car(0, "Porsche 911 Carrera", "Luxury", 260.0, 2, "Automatic", "Gasoline", "Legendary sports car delivering pure driving dynamics and iconic timeless design.", "https://images.unsplash.com/photo-1614162692292-7ac56d7f7f1e?w=800", true),
            Car(0, "Range Rover Sport", "SUV", 230.0, 5, "Automatic", "Diesel", "Exquisite British craftsmanship paired with legendary off-road capability and sublime comfort.", "https://images.unsplash.com/photo-1563720223185-11003d516935?w=800", true),
            Car(0, "Ford Mustang GT", "Luxury", 140.0, 4, "Automatic", "Gasoline", "Raw American muscle car powered by a thunderous V8 engine and bold racing heritage.", "https://images.unsplash.com/photo-1584345604476-8ec5e12e42dd?w=800", true),
            Car(0, "Jeep Wrangler Rubicon", "SUV", 135.0, 5, "Manual", "Gasoline", "The ultimate off-road icon equipped for rugged terrain and open-air exploration.", "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?w=800", true),
            Car(0, "Toyota Camry Hybrid", "Sedan", 70.0, 5, "Automatic", "Hybrid", "Efficient, dependable, and comfortable hybrid sedan for effortless commuting.", "https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb?w=800", true),
            Car(0, "Honda Civic Touring", "Economy", 50.0, 5, "Automatic", "Gasoline", "Agile, modern, and ultra-reliable compact car packed with advanced safety tech.", "https://images.unsplash.com/photo-1590362891991-f776e747a588?w=800", true)
        )

        for (car in cars) {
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
            db.insert(TABLE_CARS, null, values)
        }

        // Seed Owners
        val owner1 = ContentValues().apply {
            put("name", "Sarah Jenkins")
            put("email", "sarah@owner.com")
            put("phone", "555-0155")
            put("rating", 4.9)
            put("totalCars", 3)
            put("earnings", 4250.00)
            put("status", "Active")
            put("joinedDate", "2023-01-15")
        }
        db.insert(TABLE_OWNERS, null, owner1)

        val owner2 = ContentValues().apply {
            put("name", "Robert Downey")
            put("email", "robert@owner.com")
            put("phone", "555-0166")
            put("rating", 4.7)
            put("totalCars", 2)
            put("earnings", 2800.00)
            put("status", "Active")
            put("joinedDate", "2023-05-20")
        }
        db.insert(TABLE_OWNERS, null, owner2)

        // Seed Drivers
        val driver1 = ContentValues().apply {
            put("name", "Michael Vance")
            put("email", "michael@driver.com")
            put("phone", "555-0177")
            put("licenseNumber", "DL-987654321")
            put("experienceYears", 6)
            put("rating", 4.8)
            put("status", "Available")
            put("earnings", 1950.00)
            put("assignedCarId", 1)
        }
        db.insert(TABLE_DRIVERS, null, driver1)

        val driver2 = ContentValues().apply {
            put("name", "Elena Rostova")
            put("email", "elena@driver.com")
            put("phone", "555-0188")
            put("licenseNumber", "DL-123456789")
            put("experienceYears", 4)
            put("rating", 4.95)
            put("status", "On Trip")
            put("earnings", 2400.00)
            put("assignedCarId", 2)
        }
        db.insert(TABLE_DRIVERS, null, driver2)

        // Seed Messages
        val msg1 = ContentValues().apply {
            put("senderId", 2)
            put("senderName", "John Doe")
            put("recipientId", 1)
            put("messageText", "Hello, is the Tesla Model 3 available for this weekend?")
            put("timestamp", "10:30 AM")
        }
        db.insert(TABLE_MESSAGES, null, msg1)

        val msg2 = ContentValues().apply {
            put("senderId", 3)
            put("senderName", "Sarah Jenkins")
            put("recipientId", 2)
            put("messageText", "Yes John! Fully charged and ready for your trip.")
            put("timestamp", "10:35 AM")
        }
        db.insert(TABLE_MESSAGES, null, msg2)

        // Seed Notifications
        val notif1 = ContentValues().apply {
            put("userId", 2)
            put("title", "Booking Confirmed")
            put("message", "Your reservation for Tesla Model 3 has been successfully confirmed.")
            put("timestamp", "Yesterday")
            put("isRead", 0)
        }
        db.insert(TABLE_NOTIFICATIONS, null, notif1)

        val notif2 = ContentValues().apply {
            put("userId", 2)
            put("title", "Welcome to DriveEase!")
            put("message", "Explore our premium fleet of luxury cars and SUVs.")
            put("timestamp", "3 days ago")
            put("isRead", 1)
        }
        db.insert(TABLE_NOTIFICATIONS, null, notif2)

        // Seed Favorites
        val fav1 = ContentValues().apply {
            put("userId", 2)
            put("carId", 1)
        }
        db.insert(TABLE_FAVORITES, null, fav1)

        val fav2 = ContentValues().apply {
            put("userId", 2)
            put("carId", 5)
        }
        db.insert(TABLE_FAVORITES, null, fav2)

        // Seed Reviews
        val rev1 = ContentValues().apply {
            put("carId", 1)
            put("userId", 2)
            put("userName", "John Doe")
            put("rating", 5.0f)
            put("comment", "Absolute masterpiece of engineering! Autopilot worked flawlessly.")
            put("date", "2023-10-12")
        }
        db.insert(TABLE_REVIEWS, null, rev1)
    }
}
