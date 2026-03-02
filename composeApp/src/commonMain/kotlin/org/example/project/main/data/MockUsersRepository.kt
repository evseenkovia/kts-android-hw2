package org.example.project.main.data

import org.example.project.main.GitHubUser
import org.example.project.main.domain.UsersRepository

class MockUsersRepository : UsersRepository {
    private val mockUsers = org.example.project.mockUsers

    override suspend fun getPopularUsers(): List<GitHubUser> {
        // Имитация задержки сети
        kotlinx.coroutines.delay(1000)
        return mockUsers
    }

    override suspend fun searchUsers(query: String): List<GitHubUser> {
        // Имитация задержки сети
        kotlinx.coroutines.delay(1000)
        return mockUsers.filter { it.login.contains(query, ignoreCase = true) }
    }
}