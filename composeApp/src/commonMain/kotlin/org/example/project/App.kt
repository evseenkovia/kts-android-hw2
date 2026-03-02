package org.example.project

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.example.project.login.ui.LoginScreen
import org.example.project.main.MainScreen
import org.example.project.navigation.Login
import org.example.project.navigation.Main
import org.example.project.navigation.Onboarding
import org.example.project.onboarding.OnboardingScreen

@Composable
@Preview
fun App(
    navController: NavHostController = rememberNavController()
) {
    MaterialTheme {
        Scaffold(

        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = Onboarding,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding
                )
            ){
                composable<Onboarding>{
                    OnboardingScreen(
                        onNavigate = {
                            navController.navigate(Login){
                                popUpTo(Onboarding) { inclusive = true }
                            }
                        }
                    )
                }

                composable<Login>{ backstackEntry ->
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate(Main){
                                popUpTo(Login) { inclusive = true } // Запрет на возврат
                            }
                        }
                    )
                }

                composable<Main> {
                    MainScreen()
                }
            }
        }
    }
}
