package org.example.project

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
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kottieComposition.KottieCompositionSpec
import kottieComposition.animateKottieCompositionAsState
import kottieComposition.rememberKottieComposition
import kts_android_hw2.composeapp.generated.resources.Res
import kts_android_hw2.composeapp.generated.resources.arrow_back_24dp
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
        modifier = Modifier,
        onBack = { }
    )
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    val primaryColor = LightPurple
    val scrollState = rememberScrollState()
    // email + проверка
    var email by rememberSaveable { mutableStateOf("") }
    val emailHasErrors by derivedStateOf {
        if (email.isNotEmpty()) {
            !isValidEmail(email)
        } else {
            false
        }
    }
    // пароль + проверка
    var password by rememberSaveable { mutableStateOf("") }
    val passwordHasErrors by derivedStateOf {
        if (password.isNotEmpty()) {
            !isValidPassword(password)
        } else {
            false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center
    ) {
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
        IconButton(
            onClick = { onBack() }
        ){
            Icon(
                painter = painterResource(Res.drawable.arrow_back_24dp) ,
                contentDescription = "Back"
            )
        }
        // Анимация через аналог Lottie для KMP
        KottieAnimation(
            modifier = Modifier
                .padding(start = 8.dp, end = 8.dp)
                .fillMaxWidth()
                .aspectRatio(1f),
            composition = composition,
            progress = { animationState.progress }
        )

        Text(
            text = "Вход",
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email") },
            placeholder = { Text("example@mail.com") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            isError = emailHasErrors,
            supportingText = {
                if (emailHasErrors) {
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
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Пароль") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next
            ),
            isError = passwordHasErrors,
            supportingText = {
                if (passwordHasErrors) {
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
            onClick = {}
        )

        TextButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Забыли пароль?")
        }
    }
}
