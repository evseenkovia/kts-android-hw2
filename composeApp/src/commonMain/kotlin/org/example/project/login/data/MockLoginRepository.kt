package org.example.project.login.data

import kotlinx.coroutines.delay
import org.example.project.login.domain.LoginRepository
import org.example.project.mockLogin
import org.example.project.mockPassword

class MockLoginRepository : LoginRepository {
    override suspend fun login(username: String, password: String): Result<Unit> {
        // Имитация задержки сети
        delay(1000)

        return if (username == mockLogin && password == mockPassword) {
            Result.success(Unit)
        } else {
            Result.failure(IllegalArgumentException("Неверный email или пароль"))
        }
    }
}