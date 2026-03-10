package org.example.project.githubexplorer.domain

import org.example.project.githubexplorer.domain.model.GitHubUserModel

// Общий класс для обёртки результатов
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val exception: Throwable) : Result<Nothing>()
    object Loading : Result<Nothing>()
}

interface GitHubUsersRepository {
    suspend fun getPopularUsers(): Result<List<GitHubUserModel>>
    suspend fun searchUsers(query: String, page: Int = 1, perPage: Int = 30): Result<List<GitHubUserModel>>
}