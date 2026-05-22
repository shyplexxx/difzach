package com.example.myapplicatione.ui.theme.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplicatione.ui.theme.Accent
import com.example.myapplicatione.ui.theme.AccentInactive
import com.example.myapplicatione.ui.theme.White

@Composable
fun PrimaryButton(onClick: () -> Unit, text: String, enabled: Boolean, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Accent,
            contentColor = White,
            disabledContainerColor = AccentInactive,
            disabledContentColor = White
        ),
        modifier = modifier
            .height(56.dp)
            .fillMaxWidth()


    ) {
        Text(
            text = text,
            fontWeight = FontWeight.W600,
            fontSize = 17.sp,
            lineHeight = 24.sp
        )
    }
}

@Preview
@Composable
private fun PrimaryButtonPrev() {
    PrimaryButton(onClick = {}, text = "Далее", enabled = false)
}