package org.example.project.main

data class MainUiState(
    val searchQuery: String = "",
    val users: List<GitHubUser> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
