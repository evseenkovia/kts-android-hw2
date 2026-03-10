package org.example.project.githubexplorer.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.di.AppModule
import org.example.project.githubexplorer.domain.*

class GitHubExplorerViewModel(
    private val usersRepository: GitHubUsersRepository
) : ViewModel() {
    // Состояние экрана
    private val _state = MutableStateFlow(GitHubExplorerState())
    val state: StateFlow<GitHubExplorerState> = _state.asStateFlow()

    // Конструктор для внедрения зависимостей
    constructor() : this(AppModule.provideUsersRepository())

    // Поток для поискового запроса с debounce
    private val _searchQuery = MutableStateFlow("")
    private var currentQuery = ""
    private val perPage = 30

    init {
        loadPopularUsers()
        setupSearchFlow()
    }

    // Настройка потока поиска с debounce
    private fun setupSearchFlow() {
        _searchQuery
            .debounce(500) // Ждем 500мс после остановки ввода
            .filter { query ->
                if (query.isEmpty()) {
                    loadPopularUsers() // При пустом запросе показываем популярных юзеров
                    return@filter false
                }
                true
            }
            .distinctUntilChanged() // Исключаем повторяющиеся запросы
            .onEach { query ->
                // Сбрасываем состояние при новом поиске
                currentQuery = query
                _state.update {
                    it.copy(
                        users = emptyList(),
                        currentPage = 1,
                        hasMorePages = true,
                        isLoading = true,
                        error = null
                    )
                }
                performSearch(query, 1)
            }
            .launchIn(viewModelScope)
    }

    // Выполнение поискового запроса
    private suspend fun performSearch(query: String, page: Int) {
        when (val result = usersRepository.searchUsers(query, page, perPage)) {
            is Result.Success -> {
                val currentState = _state.value
                // При пагинации добавляем новые данные к существующим
                val newUsers = if (page == 1) {
                    result.data
                } else {
                    currentState.users + result.data
                }

                // Проверяем, есть ли еще страницы для загрузки
                val hasMorePages = when {
                    result.data.isEmpty() -> false
                    result.data.size < perPage -> false
                    page >= 10 -> false // GitHub ограничивает 10 страницами
                    else -> true
                }

                _state.update {
                    it.copy(
                        users = newUsers,
                        isLoading = false,
                        isLoadingMore = false,
                        isEmpty = newUsers.isEmpty(),
                        currentPage = page,
                        hasMorePages = hasMorePages,
                        error = null
                    )
                }
            }

            is Result.Error -> {
                _state.update {
                    it.copy(
                        isLoading = false,
                        isLoadingMore = false,
                        error = "Ошибка поиска: ${result.exception.message}",
                        isEmpty = _state.value.users.isEmpty() && page == 1
                    )
                }
            }
            Result.Loading -> {}
        }
    }

    // Подгружаем следующую страницу
    fun loadNextPage() {
        val currentState = _state.value

        // Проверяем, можно ли загрузить следующую страницу
        if (currentState.isLoading ||
            currentState.isLoadingMore ||
            !currentState.hasMorePages ||
            currentState.searchQuery.isBlank()
        ) {
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoadingMore = true) }
            performSearch(currentQuery, currentState.currentPage + 1)
        }
    }

    // Обновляем поисковый запрос при вводе текста
    fun onSearchQueryChanged(query: String) {
        _state.update { it.copy(searchQuery = query) }
        _searchQuery.value = query
    }

    // Обработка нажатия на кнопку поиска
    fun onSearchClicked() {
        val query = _state.value.searchQuery
        if (query.isNotBlank()) {
            _searchQuery.value = query
        }
    }

    // Загружаем популярных пользователей при старте
    private fun loadPopularUsers() {
        viewModelScope.launch {
            // Очищаем состояние перед загрузкой
            _state.update {
                it.copy(
                    users = emptyList(),
                    searchQuery = "",
                    isLoading = true,
                    error = null,
                    hasMorePages = false
                )
            }

            when (val result = usersRepository.getPopularUsers()) {
                is Result.Success -> {
                    _state.update {
                        it.copy(
                            users = result.data,
                            isLoading = false,
                            isEmpty = result.data.isEmpty()
                        )
                    }
                }

                is Result.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = "Ошибка загрузки: ${result.exception.message}",
                            isEmpty = true
                        )
                    }
                }

                Result.Loading -> {}
            }
        }
    }

    override fun onCleared() {
        // Отменяем все корутины при уничтожении ViewModel
        viewModelScope.coroutineContext.cancel()
        super.onCleared()
    }

    // Повторяем последний запрос при ошибке
    fun retry() {
        if (_state.value.searchQuery.isNotBlank()) {
            viewModelScope.launch {
                performSearch(_state.value.searchQuery, 1)
            }
        } else {
            loadPopularUsers()
        }
    }
}