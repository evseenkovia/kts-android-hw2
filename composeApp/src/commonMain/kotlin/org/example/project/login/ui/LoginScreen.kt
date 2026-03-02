package org.example.project.login.ui

import KottieAnimation
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import kottieComposition.KottieCompositionSpec
import kottieComposition.animateKottieCompositionAsState
import kottieComposition.rememberKottieComposition
import kts_android_hw2.composeapp.generated.resources.Res
import kts_android_hw2.composeapp.generated.resources.ic_landscape_2_24dp
import kts_android_hw2.composeapp.generated.resources.ic_mail_24dp
import kts_android_hw2.composeapp.generated.resources.ic_visibility_24dp
import kts_android_hw2.composeapp.generated.resources.ic_visibility_off_24dp
import org.example.project.theme.LightPurple
import org.example.project.theme.PrimaryButton
import org.jetbrains.compose.resources.painterResource
import utils.KottieConstants

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview(){
    LoginScreen(
        onLoginSuccess = {}
    )
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(),
    onLoginSuccess: () -> Unit
) {
    val primaryColor = LightPurple
    val scrollState = rememberScrollState()
    val state by viewModel.state.collectAsState() // Состояние

    // Подписка на событие - переход при успешном логине
    LaunchedEffect(viewModel){
        viewModel.events.collect { event ->
            when (event) {
                LoginUiEvent.LoginSuccessEvent -> onLoginSuccess()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center
    ) {
        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(CircleShape),
            model = ImageRequest.Builder(context = LocalPlatformContext.current)
                .data("https://avatars.githubusercontent.com/u/90868193?v=1")
                .build(),
            contentDescription = "Onboarding image",
            error = painterResource(Res.drawable.ic_landscape_2_24dp)
        )

        Text(
            text = "Вход",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = state.username,
            onValueChange = { viewModel.onUsernameChanged(it) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email") },
            placeholder = { Text(text = "example@mail.com", color = Color.LightGray) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            isError = state.usernameError,
            supportingText = {
                if (state.usernameError) {
                    Text(
                        text = "*Введите корректный email",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            trailingIcon = {
                Icon(
                    painterResource(Res.drawable.ic_mail_24dp),
                    contentDescription = "Email",
                    tint = primaryColor
                )
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = Color.Unspecified
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        var passwordVisible by rememberSaveable { mutableStateOf(false) }
        OutlinedTextField(
            value = state.password,
            onValueChange = { viewModel.onPasswordChanged(it) },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Пароль") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next
            ),
            isError = state.passwordError,
            supportingText = {
                if (state.passwordError) {
                    Text(
                        text = "*Формат пароля: мин. 8 символов, 1 цифра и буква",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None
            else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = {passwordVisible = !passwordVisible}){
                    Icon(
                        painterResource(
                            if (passwordVisible) Res.drawable.ic_visibility_24dp
                            else Res.drawable.ic_visibility_off_24dp
                        ),
                        contentDescription = if (!passwordVisible) "Show password"
                        else "Hide password" ,
                        tint = primaryColor
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = Color.Unspecified
            )
        )
        Spacer(modifier = Modifier.height(24.dp))

        PrimaryButton(
            modifier = Modifier
                .align(Alignment.CenterHorizontally),
            text = "Войти",
            enabled = state.isLoginButtonActive,
            onClick = { viewModel.onLoginClick() }
        )

        TextButton(
            onClick = { /*задел для восстановления пароля в будущем */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Забыли пароль?")
        }
    }
}
