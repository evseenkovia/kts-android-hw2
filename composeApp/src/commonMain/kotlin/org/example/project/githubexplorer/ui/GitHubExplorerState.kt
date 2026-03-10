package org.example.project.githubexplorer.ui

import org.example.project.githubexplorer.domain.model.GitHubUserModel

data class GitHubExplorerState(
    val searchQuery: String = "",
    val users: List<GitHubUserModel> = emptyList(),
    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,
    val error: String? = null,
    val isEmpty: Boolean = false,
    val currentPage: Int = 1,
    val hasMorePages: Boolean = true,
    val totalCount: Int = 0
)
