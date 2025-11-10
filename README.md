# BeastBuddy 🐾

Android application built as a final project.  
The app allows users to register and log in, view a list of animals, and open a details screen for each animal. The project is organized with multiple fragments inside a single activity.

## Features
- Firebase Authentication (email/password)
- Single-Activity + multiple Fragments
- Navigation between login, register, and home
- RecyclerView to display animal list
- Details screen per animal (images/info)
- Java + Android Studio project structure

## Tech Stack
- Java
- Android Studio
- Firebase Auth
- AndroidX / Material
- RecyclerView

## Project Structure
- `MainActivity.java` – hosts the fragments and handles navigation
- `fragments/` – login, register, home, animal list, animal details
- `adapters/` – RecyclerView adapters for animals (and comments if used)
- `models/` – data classes for Animal / User
- `res/layout/` – XML layouts for fragments and list rows

## How to run
1. Clone the repo:
   ```bash
   git clone https://github.com/MayaShlomo/beastbuddy-android.git
