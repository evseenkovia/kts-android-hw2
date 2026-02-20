package org.example.project

import KottieAnimation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.compose.rememberAsyncImagePainter
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import kottieComposition.KottieCompositionSpec
import kottieComposition.animateKottieCompositionAsState
import kottieComposition.rememberKottieComposition
import kts_android_hw2.composeapp.generated.resources.Res
import kts_android_hw2.composeapp.generated.resources.ic_landscape_2_24dp
import org.example.project.theme.DarkPurple
import org.example.project.theme.PrimaryButton
import org.example.project.theme.LightPurple
import org.example.project.theme.PrimaryButtonColorsList
import org.jetbrains.compose.resources.painterResource
import utils.KottieConstants

@Preview(showBackground = true)
@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onNavigate: () -> Unit = {}
){
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f),
            model = ImageRequest.Builder(context = LocalPlatformContext.current)
                .data("https://avatars.githubusercontent.com/u/90868193?v=1")
                .memoryCachePolicy(CachePolicy.DISABLED) // Отключаем кэш в памяти
                .diskCachePolicy(CachePolicy.DISABLED)   // Отключаем кэш на диске
                .build(),
            contentDescription = "Onboarding image",
            error = painterResource(Res.drawable.ic_landscape_2_24dp),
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
        PrimaryButton(
            text = "Войти",
            onClick = { onNavigate() }
        )
    }
}
