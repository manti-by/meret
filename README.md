# Meres

A simple Android voice input application that allows users to record speech, transcribe it to text, and send the text to an API endpoint.

## Features

- **Voice Recording**: Tap the microphone button to record your voice
- **Speech-to-Text**: Automatically transcribes recorded speech to text
- **API Submission**: Send transcribed text to any REST API endpoint

## Screenshots

The app features:
- A centered text input field with placeholder
- Two round buttons with icons (microphone for recording, send arrow for API submission)
- Dark green theme

## Requirements

- Android 7.0 (API 24) or higher
- Microphone permission (for voice recording)
- Internet permission (for API calls)

## Building

### Prerequisites

- Java 17+
- Gradle 8.7 (or use the included wrapper)
- Android SDK 34

### Commands

```bash
# Setup Gradle wrapper (first time only)
make setup

# Build debug APK
make build

# Clean build artifacts
make clean
```

### Output

The debug APK will be generated at:
```
app/build/outputs/apk/debug/app-debug.apk
```

## Project Structure

```
.
├── app/
│   ├── src/main/
│   │   ├── java/com/example/meret/
│   │   │   ├── MainActivity.kt
│   │   │   └── MainViewModel.kt
│   │   ├── res/
│   │   │   ├── layout/activity_main.xml
│   │   │   ├── values/
│   │   │   │   ├── colors.xml
│   │   │   │   ├── strings.xml
│   │   │   │   └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── Makefile
```

## License

MIT
