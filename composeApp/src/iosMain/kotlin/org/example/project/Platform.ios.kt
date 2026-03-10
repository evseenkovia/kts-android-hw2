package org.example.project

import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import platform.UIKit.UIDevice

class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual class HttpClientEngineFactory {
    actual fun createEngine(): HttpClientEngine {
        return Darwin.create()
    }
}

actual class NapierInitializer {
    actual fun initialize() {
        Napier.base(DebugAntilog())
    }
}