# PauversilTV

### PauversilTV is a modern Android movie browsing demo application built using Jetpack Compose.
The app demonstrates clean UI design, composable architecture, and simple navigation between a movie list screen and a detailed movie screen.

## Screenshot
<p align="center">
  <img src="https://github.com/user-attachments/assets/cd57ce7a-de7f-4aca-b411-87a862d1d2cf" width="200"/>
  <img src="https://github.com/user-attachments/assets/8d6d4963-58b7-44e2-8780-8054fa8e84a4" width="200"/>
</p>

### Movie List Screen
Displays a list of movies with,
- Poster image
- Movie title
- Director
- Release year
- Expandable section indicator

### Movie Detail Screen
Displays,
- Selected movie information
- Gallery of related movie images
- Clean top app bar with back navigation

## Features
- Built entirely with Jetpack Compose
- Modern Material Design UI
- LazyColumn movie list
- Navigation between screens
- Expandable movie cards
- Image loading support
- Clean card-based layout
- Reusable composables

## Tech Stack
- Kotlin
- Jetpack Compose
- Compose Navigation
- Material 3
- Android Studio

## Project Structure
```
com.pauversildo.pauversiltv
│
├── ui/
│   ├── screens/
│   ├── components/
│   └── theme/
│
├── model/
│
└── MainActivity.kt
```

## Getting Started
### Prerequisites
- Android Studio Hedgehog or newer
- Kotlin 1.9+
- Minimum SDK 26+

### Installation
1. Clone the repository
`git clone https://github.com/yourusername/PauversilTV.git`
2. Open the project in Android Studio
3. Sync Gradle
4. Run the app on an emulator or physical device

## Future Improvements
- Add search functionality
- Connect to a real movie API (TMDB)
- Add animations (expand/collapse transitions)
- Add favorites feature
- Add pagination
- Dark mode support

## License
This project is for educational and demonstration purposes.
