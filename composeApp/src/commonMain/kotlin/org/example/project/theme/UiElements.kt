package org.example.project.theme

import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String,
    textColor: Color = TextColor,
    colors: List<Color> = PrimaryButtonColorsList,
    onClick: () -> Unit,
    enabled: Boolean = true
){
    Button(
        modifier = modifier.width(128.dp),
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