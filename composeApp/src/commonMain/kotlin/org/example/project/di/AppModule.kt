package org.example.project.di

import io.ktor.client.engine.HttpClientEngine
import org.example.project.githubexplorer.data.GitHubUsersRepositoryImpl
import org.example.project.githubexplorer.data.network.GitHubApiClient
import org.example.project.githubexplorer.data.network.GitHubApiService
import org.example.project.githubexplorer.data.network.GitHubApiServiceImpl
import org.example.project.githubexplorer.domain.GitHubUsersRepository

object AppModule {
    private lateinit var gitHubApiService: GitHubApiService
    private lateinit var gitHubUsersRepository: GitHubUsersRepository

    fun initializeWithEngine(engine: HttpClientEngine) {
        val httpClient = GitHubApiClient.createClient(engine)
        gitHubApiService = GitHubApiServiceImpl(httpClient)
        gitHubUsersRepository = GitHubUsersRepositoryImpl(gitHubApiService)
    }

    fun provideUsersRepository(): GitHubUsersRepository = gitHubUsersRepository
}