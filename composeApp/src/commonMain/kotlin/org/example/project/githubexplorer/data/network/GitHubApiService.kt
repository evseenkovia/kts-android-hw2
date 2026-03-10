package org.example.project.githubexplorer.data.network

import io.ktor.client.*
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*
import org.example.project.githubexplorer.data.network.model.GitHubUserDto
import org.example.project.githubexplorer.data.network.model.UserSearchResponse

interface GitHubApiService {
    suspend fun searchUsers(query: String, page: Int = 1, perPage: Int = 30): UserSearchResponse
    suspend fun getUserDetails(username: String): GitHubUserDto
}

class GitHubApiServiceImpl(
    private val client: HttpClient
) : GitHubApiService {

    override suspend fun searchUsers(
        query: String,
        page: Int,
        perPage: Int
    ): UserSearchResponse {
        return client.get {
            url {
                path("search", "users")
                parameters.append("q", query)
                parameters.append("page", page.toString())
                parameters.append("per_page", perPage.toString())
            }
        }.body()
    }

    override suspend fun getUserDetails(username: String): GitHubUserDto {
        return client.get {
            url {
                path("users", username)
            }
        }.body()
    }
}