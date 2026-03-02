package org.example.project.main.domain

import org.example.project.main.GitHubUser

interface UsersRepository {
    suspend fun getPopularUsers(): List<GitHubUser>
    suspend fun searchUsers(query: String): List<GitHubUser>
}