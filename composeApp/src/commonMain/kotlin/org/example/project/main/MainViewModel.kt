package org.example.project.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.main.data.MockUsersRepository
import org.example.project.main.domain.UsersRepository
import org.example.project.mockUsers

class MainViewModel(
    private val usersRepository: UsersRepository = MockUsersRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(MainUiState())
    val state: StateFlow<MainUiState> = _state.asStateFlow()

    init {
        // Загружаем популярных пользователей при старте
        loadPopularUsers()
    }

    fun onSearchQueryChanged(query: String) {
        _state.update { it.copy(searchQuery = query) }
    }

    fun onSearchClicked() {
        val query = _state.value.searchQuery
        if (query.isNotBlank()) {
            searchUsers(query)
        }
    }

    private fun loadPopularUsers() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            // Задержка для имитации загрузки
            delay(1000)

            // Загрузка моковых данных из репозитория
            try {
                val users = usersRepository.getPopularUsers()
                _state.update {
                    it.copy(
                        users = users,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = "Ошибка загрузки: ${e.message}"
                    )
                }
            }
        }
    }

    private fun searchUsers(query: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null, users = emptyList()) }

            try {
                val users = usersRepository.searchUsers(query)

                if (users.isEmpty()) {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = "Пользователи не найдены"
                        )
                    }
                } else {
                    _state.update {
                        it.copy(
                            users = users,
                            isLoading = false
                        )
                    }
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = "Ошибка поиска: ${e.message}"
                    )
                }
            }
        }
    }
}
