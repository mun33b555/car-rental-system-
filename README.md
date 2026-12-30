# DriveEase - Car Rental System (Android App)

DriveEase is a fully functional, modern Android application built for renting cars. It implements **Clean Architecture**, **MVVM pattern**, **Use Cases**, and **SQLite database persistence** using native Android `SQLiteOpenHelper`.

---

## 🏗️ Architecture & Design Patterns

The project follows a robust layered architecture ensuring separation of concerns, testability, and scalability:

1. **Presentation Layer**:
   - Activities (`SplashActivity`, `LoginActivity`, `RegisterActivity`, `MainActivity`, `CarDetailActivity`, `MyBookingsActivity`, `AdminActivity`)
   - ViewModels / Controllers (`AuthViewModel`, `CarCatalogViewModel`, `CarDetailViewModel`, `BookingViewModel`, `AdminViewModel`)
   - Adapters (`CarAdapter`, `BookingAdapter`)
   - Material 3 UI/UX with custom themes, vector drawables, and responsive card layouts.

2. **Domain Layer (Use Cases)**:
   - Encapsulates core business logic and rules:
     - `LoginUseCase`: Validates user credentials.
     - `RegisterUseCase`: Handles user sign-up and validation.
     - `GetCarsUseCase`: Retrieves available car inventory.
     - `GetCarDetailsUseCase`: Fetches specific car details.
     - `BookCarUseCase`: Validates and processes car rental bookings.
     - `GetUserBookingsUseCase`: Retrieves active/past bookings for customers or all bookings for admins.
     - `CancelBookingUseCase`: Handles booking cancellation.
     - `AddCarUseCase`: Admin use case for adding new cars to the inventory.

3. **Data Layer (SQLite Database)**:
   - `CarRentalDbHelper`: Native `SQLiteOpenHelper` managing relational database creation, upgrades, and initial data seeding.
   - `CarRentalRepository`: Data access repository communicating directly with the SQLite database via structured SQL queries and cursors.

---

## 🗄️ SQLite Database Schema

The SQLite database (`car_rental.db`) contains three core tables:

### 1. `users` Table
- `id` (INTEGER, Primary Key, Auto-increment)
- `name` (TEXT)
- `email` (TEXT, Unique)
- `phone` (TEXT)
- `password` (TEXT)
- `role` (TEXT: `"customer"` or `"admin"`)

### 2. `cars` Table
- `id` (INTEGER, Primary Key, Auto-increment)
- `name` (TEXT)
- `category` (TEXT: `"SUV"`, `"Sedan"`, `"Luxury"`, `"Economy"`)
- `pricePerDay` (REAL)
- `seats` (INTEGER)
- `transmission` (TEXT: `"Automatic"`, `"Manual"`)
- `fuelType` (TEXT: `"Gasoline"`, `"Electric"`, `"Hybrid"`)
- `description` (TEXT)
- `imageUrl` (TEXT)
- `isAvailable` (INTEGER: `0` or `1`)

### 3. `bookings` Table
- `id` (INTEGER, Primary Key, Auto-increment)
- `carId` (INTEGER, Foreign Key to `cars`)
- `userId` (INTEGER, Foreign Key to `users`)
- `startDate` (TEXT)
- `endDate` (TEXT)
- `totalPrice` (REAL)
- `status` (TEXT: `"Confirmed"`, `"Cancelled"`, `"Completed"`)
- `bookingDate` (TEXT)

---

## 🚀 Key Features

- **Splash Screen**: Branded animated splash screen verifying user login session.
- **Authentication**: Secure Login & Registration screens with validation and demo admin account.
- **Car Catalog & Exploration**:
  - Filter by categories (SUV, Sedan, Luxury, Economy).
  - Real-time search bar for cars by name or features.
  - Detailed car specification cards (seats, transmission, fuel type, daily rate).
- **Rental Booking Use Case**:
  - Select rental start and end dates.
  - Automatic total price calculation based on rental duration.
  - Instant confirmation and SQLite persistence.
- **My Bookings & History**:
  - View active and past bookings with status badges.
  - Cancel bookings with instant updates.
- **Admin Panel**:
  - Add new cars to the inventory system.
  - View all system bookings across all users.

---

## 🔑 Demo Accounts

- **Admin Account**:
  - Email: `admin@carrental.com`
  - Password: `admin123`
- **Customer Account**:
  - Email: `john@example.com`
  - Password: `password123`
  *(Or register a new account instantly via the Sign Up screen).*

---

## 🛠️ Setup & Execution Instructions

1. Open the project in **Android Studio**.
2. Run **Gradle Sync** to ensure all dependencies are resolved.
3. Connect an Android emulator or physical device (Min SDK 33).
4. Click **Run** (`Shift + F10`) to build and launch the app.
