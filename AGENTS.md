# Meres - Android Voice Input App

## Project Overview

- **Project Name**: Meres
- **Type**: Android Native Application
- **Core Functionality**: Voice recording with speech-to-text transcription and API text submission

## Technology Stack

- **Language**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34
- **Architecture**: MVVM (Model-View-ViewModel)
- **Build System**: Gradle 8.7

### Dependencies

- AndroidX Core KTX
- AndroidX AppCompat
- Material Components
- ConstraintLayout
- AndroidX Lifecycle (ViewModel + LiveData)
- AndroidX Activity KTX
- OkHttp 4.12.0
- Kotlin Coroutines

## Build Commands

```bash
make setup   # Generate Gradle wrapper
make build   # Build debug APK
make clean   # Clean build artifacts
```

## APK Location

```
app/build/outputs/apk/debug/app-debug.apk
```

## Features

1. Centered text input field with placeholder
2. Record button - captures voice and transcribes to text
3. Send button - POSTs text to API endpoint

## Permissions

- `RECORD_AUDIO` - For voice recognition
- `INTERNET` - For API calls
