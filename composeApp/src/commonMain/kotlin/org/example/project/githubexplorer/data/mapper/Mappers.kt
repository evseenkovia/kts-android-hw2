package org.example.project.githubexplorer.data.mapper

import org.example.project.githubexplorer.data.network.model.GitHubUserDto
import org.example.project.githubexplorer.domain.model.GitHubUserModel

fun GitHubUserDto.toDomain(): GitHubUserModel {
    return GitHubUserModel(
        id = id,
        login = login,
        avatarUrl = avatarUrl,
        htmlUrl = htmlUrl,
        type = type
    )
}

fun List<GitHubUserDto>.toDomain(): List<GitHubUserModel> {
    return map { it.toDomain() }
}