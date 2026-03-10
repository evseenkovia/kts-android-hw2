package org.example.project.githubexplorer.data.network

import io.ktor.client.*
import io.ktor.client.engine.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import io.github.aakira.napier.Napier
import io.ktor.client.plugins.*

object GitHubApiClient {
    private const val BASE_URL = "https://api.github.com"

    // Создание клиента с учетом платформы
    fun createClient(engine: HttpClientEngine): HttpClient {
        return HttpClient(engine) {
            // Установка базового URL для всех запросов
            defaultRequest {
                url(BASE_URL)
            }

            // Настройка ContentNegotiation
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true  // GitHub может возвращать лишние поля
                })
            }

            // Настройка логирования с Napier
            install(Logging) {
                logger = object : Logger {
                    override fun log(message: String) {
                        Napier.v(tag = "HTTP Client", message = message)
                    }
                }
                level = LogLevel.ALL
            }

            // Таймауты
            install(HttpTimeout) {
                requestTimeoutMillis = 15000
                connectTimeoutMillis = 15000
                socketTimeoutMillis = 15000
            }
        }
    }
}