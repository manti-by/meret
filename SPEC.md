# Meret Android App - Specification

## 1. Project Overview
- **Project Name**: Meret
- **Core Functionality**: A simple Android app with voice recording for speech-to-text input and API text submission.

## 2. Technology Stack & Choices
- **Language**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34
- **Architecture**: MVVM with ViewModel
- **Key Libraries**:
  - Android Speech Recognition (built-in)
  - OkHttp for API calls
  - Kotlin Coroutines for async operations
  - ViewModel & LiveData for state management
- **State Management**: ViewModel + LiveData

## 3. Feature List
1. Centered text input field
2. Voice record button - records speech, transcribes to text, appends to input field
3. Send button - sends input text to a configurable API endpoint

## 4. UI/UX Design
- Single screen with vertical layout
- Centered input field (EditText) taking full width with padding
- Two buttons side by side below the input:
  - "Record" button (left)
  - "Send" button (right)
- Simple Material Design styling
- Recording indicator when voice is being captured
