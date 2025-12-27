# NotificationApp

## Overview
NotificationApp is a Kotlin Multiplatform (KMP) project designed to demonstrate the use of notifications across multiple platforms, including Android and iOS.

## Features
- Cross-platform support using Kotlin Multiplatform.
- Compose Multiplatform for UI development.
- Dependency injection with Koin.
- Notification handling.

## Badges
![Kotlin Version](https://img.shields.io/badge/Kotlin-2.3.0-blue)
![Compose Multiplatform Version](https://img.shields.io/badge/Compose%20Multiplatform-1.9.3-green)
![iOS Version](https://img.shields.io/badge/iOS-26.2-orange)

## Requirements
- Android Compile SDK: 36
- Android Minimum SDK: 24
- Android Target SDK: 36
- Kotlin: 2.3.0
- Compose Multiplatform: 1.9.3

## Getting Started
1. Clone the repository:
   ```bash
   git clone git@github.com:Rohit-554/NotificationApp.git
   ```
2. Open the project in your favorite IDE (e.g., IntelliJ IDEA).
3. Build and run the project for your desired platform.

## Project Structure
- `commonMain`: Shared code for all platforms.
- `androidMain`: Android-specific code.
- `iosMain`: iOS-specific code.

## Dependencies
- [Kotlin Multiplatform](https://kotlinlang.org/docs/multiplatform.html)
- [Compose Multiplatform](https://github.com/JetBrains/compose-multiplatform)
- [Koin](https://insert-koin.io/)

## License
This project is licensed under the MIT License.
