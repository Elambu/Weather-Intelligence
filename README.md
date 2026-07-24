# Weather Intelligence

A modern Android weather application built with 
**Kotlin**, **Jetpack Compose**, **MVVM**, **Clean Architecture**, and **Material 3**.

Weather Intelligence provides real-time weather information, hourly forecasts, 7-day forecasts, weather animations, offline support, and severe weather notifications with a beautiful and responsive UI.

---

# Features

- Modern Material 3 UI
- Current Location Weather
- Search Weather by City
- Hourly Weather Forecast
- 7-Day Weather Forecast
- Dynamic Weather Backgrounds
- Weather Animations
- Glassmorphism UI
- Pull to Refresh
- Live Weather Data
- Offline Cache using Room
- Severe Weather Notifications
- Dynamic Day/Night Theme

# Architecture

The project follows **Clean Architecture** with **MVVM**.

```
Presentation
│
├── Compose UI
├── ViewModel
│
Domain
│
├── UseCases
├── Repository
├── Models
│
Data
│
├── Remote API
├── Local Database
├── Repository Implementation
│
Core
│
├── Network
├── Database
├── Location
├── Notification
```

---

# Tech Stack

- Kotlin
- Jetpack Compose
- Material Design 3
- MVVM
- Clean Architecture
- Hilt Dependency Injection
- Retrofit
- OkHttp
- Room Database
- Kotlin Coroutines
- Flow
- WorkManager
- Lottie Animation
- Google Location Services

# Libraries

| Library | Purpose |
|----------|----------|
| Jetpack Compose | UI |
| Material3 | UI Components |
| Hilt | Dependency Injection |
| Retrofit | REST API |
| OkHttp | Networking |
| Room | Local Database |
| Coroutines | Asynchronous Programming |
| Flow | Reactive Data Stream |
| WorkManager | Background Tasks |
| Coil | Image Loading |
| Lottie | Weather Animations |

# Project Structure

```
com.elam.weatherintelligence

├── core
│   ├── common
│   ├── database
│   ├── location
│   └── notification
│
├── data
│   ├── local
│   ├── mapper
│   ├── remote
│   └── repository
│
├── domain
│   ├── model
│   ├── repository
│   └── usecase
│
├── presentation
│   ├── components
│   ├── home
│   ├── search
│
├── navigation
│
└── ui

# Weather API

Powered by:

**WeatherAPI.com**

https://www.weatherapi.com/

# Getting Started

### Clone the project

```bash
https://github.com/Elambu/Weather-Intelligence
```

### Open in Android Studio

Open the project using Android Studio Meerkat or later.

### Add API Key

Create a file named:

```
Constants.kt
```

Add your Weather API key:

```kotlin
const val API_KEY = "YOUR_API_KEY"
```

---

# 📸 App Flow

```
Splash Screen

      ↓

Home Screen

      ↓

Search Weather

      ↓

Current Location

      ↓

Weather Forecast

      ↓

Background Notifications

# 👨‍💻 Author

**Elambarithy Rajendran**

Senior Android Developer

- Kotlin
- Jetpack Compose
- Clean Architecture
- MVVM
- Android SDK Development

# LinkedIn:
https://www.linkedin.com/in/elambarithy-r-7a1a50239

---


## ⭐ If you like this project

Please consider giving it a ⭐ on GitHub.
