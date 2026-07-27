# Practicle 07 - Android Concurrency & Services Demo

This project is a practical demonstration of concurrency in Android, comparing traditional thread-blocking methods with modern asynchronous programming using **Kotlin Coroutines**. It also includes an implementation of a **Foreground Service** to handle background tasks effectively.

## 🚀 Features

- **UI Thread Management**: Demonstrates the impact of blocking the main thread using `Thread.sleep()` vs. non-blocking operations with `delay()`.
- **Kotlin Coroutines**: Shows how to use `CoroutineScope` and `Dispatchers.Main` to perform background tasks and update the UI safely.
- **Foreground Service**: Implementation of a background service that remains active with a persistent notification, ensuring the task is not killed by the system.
- **Notification Integration**: Uses `NotificationChannel` and `NotificationCompat` for service visibility.
- **Modern Gradle Setup**: Uses **Gradle Version Catalog** (`libs.versions.toml`) for clean dependency management.

## 🛠 Project Structure

- **MainActivity.kt**: The main entry point where UI interactions are handled.
- **ForegroundService.kt**: Handles background tasks that require service persistence.
- **activity_main.xml**: A simple layout with buttons to trigger different concurrency scenarios.
- **libs.versions.toml**: Centralized dependency management.

## 🚦 How to Use

1. **Thread.sleep() Button**: Clicking this will block the UI thread. You will notice the app becomes unresponsive for 3 seconds as it waits for the sleep to finish.
2. **Coroutine delay() Button**: Clicking this uses Kotlin Coroutines. The UI remains responsive, and the button text updates smoothly after the delay.
3. **Foreground Service**: (If integrated into UI) Demonstrates how to start a persistent background task that alerts the user via a notification and a Toast message upon completion.

## 🔧 Technologies Used

- **Language**: Kotlin
- **Concurrency**: Kotlin Coroutines
- **Android Components**: Foreground Services, Notifications, AppCompat/ComponentActivity
- **Build System**: Gradle (Kotlin DSL)

## 📦 Setup

1. Clone the repository.
2. Open the project in **Android Studio**.
3. Sync Gradle to download dependencies.
4. Run the app on an emulator or a physical device.

---
*Created as part of Android Development practice.*
