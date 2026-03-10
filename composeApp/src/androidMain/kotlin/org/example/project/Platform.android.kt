package org.example.project

import android.os.Build
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

actual class HttpClientEngineFactory {
    actual fun createEngine(): HttpClientEngine {
        return OkHttp.create { /*настройки соединения*/ }
    }
}

actual class NapierInitializer {
    actual fun initialize() {
        Napier.base(DebugAntilog())
    }
}