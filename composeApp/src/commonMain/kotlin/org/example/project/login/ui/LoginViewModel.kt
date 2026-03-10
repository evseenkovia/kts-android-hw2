package org.example.project.login.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.login.data.MockLoginRepository
import org.example.project.login.domain.LoginRepository
import org.example.project.mockLogin
import org.example.project.mockPassword

class LoginViewModel(
    private val loginRepository: LoginRepository = MockLoginRepository()
) : ViewModel() {
    // Создаем переменную для сохранения состояния + открываем к ней доступ для чтения
    private val _state = MutableStateFlow(LoginUiState())
    val state : StateFlow<LoginUiState> = _state.asStateFlow()

    private val _events = MutableSharedFlow<LoginUiEvent>() // Создаем
    val events = _events.asSharedFlow() // Даем доступ для чтения

    // Эмитим события
    suspend fun produceEvent(event: LoginUiEvent) {
        _events.emit(event)
    }

    // Обновление состояния + проверка username
    fun onUsernameChanged(username: String){
        _state.update { currentState ->
            currentState.copy(username = username, usernameError = !isValidEmail(username))
        }
    }

    // Обновление состояния + проверка пароля
    fun onPasswordChanged(password: String){
        _state.update { currentState ->
            currentState.copy(password = password, passwordError = !isValidPassword(password))
        }
    }

    // Проверка email (упрощенная)
    private fun isValidEmail(email: String): Boolean {
        if (email.isBlank()) return false
        // Регулярное выражение для email
        val emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
        return emailRegex.matches(email)
    }

    // Проверка пароля (длина, буквы и цифры)
    private fun isValidPassword(password: String): Boolean {
        if (password.length < 8) return false

        val hasLetter = password.any { it.isLetter() }
        val hasDigit = password.any { it.isDigit() }

        return hasLetter && hasDigit
    }

    // Обработчик кнопки входа
    fun onLoginClick(){
        val currentState = _state.value

        viewModelScope.launch {

            _state.update { it.copy(isLoading = true) } // процесс загрузки данных

            val result = loginRepository.login(currentState.username, currentState.password)

            _state.update { it.copy(isLoading = false) } // выход из загрузки

            result.onSuccess {
                _events.emit(LoginUiEvent.LoginSuccessEvent)
            }.onFailure { exception ->
                _state.update {
                    it.copy(error = exception.message ?: "Ошибка авторизации")
                }
            }
        }
    }
}