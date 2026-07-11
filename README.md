# Navigation 3 Sample

A hands-on exploration and implementation of the **Jetpack Navigation 3** library in Android. This project is built following the official Google documentation to understand the latest patterns for state-first navigation in Jetpack Compose.

## 📌 Project Overview

This project serves as a sandbox for implementing and understanding the new **Navigation 3** API (currently in development/RC). Unlike the previous string-based or type-safe routes in Navigation Component, Navigation 3 focuses on a state-driven approach, making it easier to handle complex navigation scenarios like multi-stack navigation and adaptive layouts.

### Key Objectives
- Implement **Navigation 3** using the official Google documentation.
- Understand the integration of `adaptive-navigation3` for modern UI patterns.
- Explore state-based routing versus traditional graph-based routing.
- Practice passing custom data models (using `kotlinx.serialization`) between screens.

## 🛠 Tech Stack

- **Kotlin** (2.1.0+)
- **Jetpack Compose** (BOM 2024.09.00)
- **Navigation 3 Libraries:**
    - `androidx.navigation3:navigation3-runtime`
    - `androidx.navigation3:navigation3-ui`
    - `androidx.compose.material3.adaptive:adaptive-navigation3`
- **Architecture:** MVVM with `lifecycle-viewmodel-navigation3` integration.

## 📖 What I've Learned

- **State-Driven Navigation:** How to treat the backstack as a simple list of states.
- **Adaptive UI:** Using the navigation library in sync with Material 3 Adaptive layouts.
- **Type Safety:** Leveraging Kotlin Serialization for robust argument passing.

## 🚀 Getting Started

1. Clone the repository:
2. Open the project in **Android Studio (Ladybug or newer)**.
3. Sync Gradle and run the app on an emulator or physical device.
---
*This is a learning project intended to document the transition to the next generation of Android Navigation.*
