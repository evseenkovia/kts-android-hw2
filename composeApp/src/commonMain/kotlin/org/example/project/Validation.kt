package org.example.project

// Проверка email (упрощенная)
fun isValidEmail(email: String): Boolean {
    if (email.isBlank()) return false
    // Регулярное выражение для email
    val emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
    return emailRegex.matches(email)
}

// Проверка пароля (длина, буквы и цифры)
fun isValidPassword(password: String): Boolean {
    if (password.length < 8) return false

    val hasLetter = password.any { it.isLetter() }
    val hasDigit = password.any { it.isDigit() }

    return hasLetter && hasDigit
}