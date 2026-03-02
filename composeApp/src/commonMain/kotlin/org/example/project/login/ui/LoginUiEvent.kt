package org.example.project.login.ui

// Перечисление событий
sealed class LoginUiEvent {
    object LoginSuccessEvent : LoginUiEvent()
}