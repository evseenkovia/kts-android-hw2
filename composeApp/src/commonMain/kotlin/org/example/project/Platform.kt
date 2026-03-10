package org.example.project

import io.ktor.client.engine.HttpClientEngine

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect class HttpClientEngineFactory {
    fun createEngine(): HttpClientEngine
}

expect class NapierInitializer {
    fun initialize()
}