package org.example.project.githubexplorer.data.network.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class GitHubUserDto(
    val login: String,
    val id: Int,
    @SerialName("avatar_url")
    val avatarUrl: String,
    @SerialName("html_url")
    val htmlUrl: String,
    val type: String
)

@Serializable
data class UserSearchResponse(
    @SerialName("total_count")
    val totalCount: Int,
    val items: List<GitHubUserDto>
)