package org.example.project.githubexplorer.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class GitHubUserModel(
    val id: Int,
    val login: String,
    val avatarUrl: String,
    val htmlUrl: String,
    val type: String
)