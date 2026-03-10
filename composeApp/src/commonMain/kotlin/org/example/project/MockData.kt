package org.example.project

import org.example.project.githubexplorer.domain.model.GitHubUserModel

val mockLogin = "alex@example.com"
val mockPassword = "user1234"

val mockUsers = listOf(
    GitHubUserModel(1, "google", "https://avatars.githubusercontent.com/u/1342004?v=4", "https://github.com/google", "Organization"),
    GitHubUserModel(2, "facebook", "https://avatars.githubusercontent.com/u/69631?v=4", "https://github.com/facebook", "Organization"),
    GitHubUserModel(3, "microsoft", "https://avatars.githubusercontent.com/u/6154722?v=4", "https://github.com/microsoft", "Organization"),
    GitHubUserModel(4, "torvalds", "https://avatars.githubusercontent.com/u/1024025?v=4", "https://github.com/torvalds", "User"),
    GitHubUserModel(5, "jakewharton", "https://avatars.githubusercontent.com/u/66577?v=4", "https://github.com/jakewharton", "User"),
    GitHubUserModel(6, "square", "https://avatars.githubusercontent.com/u/82592?v=4", "https://github.com/square", "Organization"),
    GitHubUserModel(7, "JetBrains", "https://avatars.githubusercontent.com/u/878437?v=4", "https://github.com/JetBrains", "Organization"),
    GitHubUserModel(8, "apache", "https://avatars.githubusercontent.com/u/47359?v=4", "https://github.com/apache", "Organization"),
    GitHubUserModel(9, "android", "https://avatars.githubusercontent.com/u/32689599?v=4", "https://github.com/android", "Organization"),
    GitHubUserModel(10, "Kotlin", "https://avatars.githubusercontent.com/u/8079861?v=4", "https://github.com/Kotlin", "Organization")
)