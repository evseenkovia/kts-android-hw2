package org.example.project.githubexplorer.data

import org.example.project.githubexplorer.data.mapper.toDomain
import org.example.project.githubexplorer.domain.Result
import org.example.project.githubexplorer.data.network.GitHubApiService
import io.github.aakira.napier.Napier
import kotlinx.io.IOException
import org.example.project.githubexplorer.domain.GitHubUsersRepository
import org.example.project.githubexplorer.domain.model.GitHubUserModel
import kotlin.collections.emptyList

class GitHubUsersRepositoryImpl(
    private val apiService: GitHubApiService
) : GitHubUsersRepository {

    // Кэш для популярных пользователей (можно заменить на реальный запрос)
    private val popularUsers = listOf(
        "google", "square", "jetbrains", "microsoft",
        "apple", "facebook", "netflix", "spotify"
    )

    override suspend fun getPopularUsers(): Result<List<GitHubUserModel>> {
        return try {
            Napier.d(tag = "Repository", message = "Loading popular users")

            // Загружаем детали для каждого популярного пользователя
            val users = mutableListOf<GitHubUserModel>()

            for (username in popularUsers) {
                try {
                    val userDto = apiService.getUserDetails(username)
                    users.add(userDto.toDomain())
                } catch (e: Exception) {
                    Napier.e(tag = "Repository", message = "Failed to load user: $username", throwable = e)
                }
            }

            if (users.isEmpty()) {
                Result.Error(Exception("Не удалось загрузить популярных пользователей"))
            } else {
                Result.Success(users)
            }
        } catch (e: IOException) {
            Napier.e(tag = "Repository", message = "Network error", throwable = e)
            Result.Error(Exception("Ошибка сети: ${e.message}"))
        } catch (e: Exception) {
            Napier.e(tag = "Repository", message = "Unexpected error", throwable = e)
            Result.Error(Exception("Неожиданная ошибка: ${e.message}"))
        }
    }

    // В UsersRepositoryImpl.kt
    override suspend fun searchUsers(
        query: String,
        page: Int,
        perPage: Int
    ): Result<List<GitHubUserModel>> {
        return try {
            Napier.d(tag = "Repository", message = "Searching users with query: $query, page: $page")

            val response = apiService.searchUsers(query, page, perPage)

            // GitHub API возвращает заголовок Link с информацией о пагинации
            // Но через Ktor его нужно получать отдельно

            Napier.d(tag = "Repository", message = "Got ${response.items.size} users, total_count=${response.totalCount}")

            if (response.items.isEmpty()) {
                Result.Success(emptyList())
            } else {
                Result.Success(response.items.toDomain())
            }
        } catch (e: Exception) {
            Napier.e(tag = "Repository", message = "Error during search", throwable = e)
            Result.Error(e)
        }
    }
}