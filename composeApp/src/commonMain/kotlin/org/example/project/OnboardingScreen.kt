package org.example.project

import KottieAnimation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kottieComposition.KottieCompositionSpec
import kottieComposition.animateKottieCompositionAsState
import kottieComposition.rememberKottieComposition
import kts_android_hw2.composeapp.generated.resources.Res
import org.example.project.theme.DarkPurple
import org.example.project.theme.LightPurple
import utils.KottieConstants

@Preview(showBackground = true)
@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onNavigate: () -> Unit = {}
){
    // Настройки анимации
    var animation by remember { mutableStateOf("") }

    LaunchedEffect(Unit){
        animation = Res.readBytes("files/animation.json").decodeToString()
    }

    val composition = rememberKottieComposition(
        spec = KottieCompositionSpec.File(animation)
    )

    val animationState by animateKottieCompositionAsState(
        composition = composition,
        iterations = KottieConstants.IterateForever
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Анимация через аналог Lottie для KMP
        KottieAnimation(
            modifier = Modifier
                .padding(start = 8.dp, end = 8.dp, top = 128.dp)
                .fillMaxWidth()
                .aspectRatio(1f),
            composition = composition,
            progress = { animationState.progress }
        )
        Text(
            text = "Перейти к авторизации",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Это лучший способ начать работу с приложением!",
            style = MaterialTheme.typography.bodyMedium
        )
        // Кнопка перехода на экран логина
        GradientButton(
            text = "Войти",
            textColor = Color.White,
            colors = listOf(
                LightPurple,
                Color.White,
                DarkPurple,
                Color.Gray
            ),
            onClick = { onNavigate() }
        )
    }

}

@Composable
fun GradientButton(
    text: String,
    textColor: Color,
    colors: List<Color>,
    onClick: () -> Unit
){
    Button(
        modifier = Modifier.width(128.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors[0],
            contentColor = colors[1],
            disabledContainerColor = colors[2],
            disabledContentColor = colors[3]
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 10.dp
        ),
        onClick = { onClick() },

    ){
        Text(
            text = text,
            color = textColor,
            fontFamily = FontFamily.SansSerif
        )
    }
}