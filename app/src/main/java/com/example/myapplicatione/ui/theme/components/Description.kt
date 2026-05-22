package com.example.myapplicatione.ui.theme.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.myapplicatione.ui.theme.Black

@Composable
fun Descriprion(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontWeight = FontWeight.W400,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        color = Black,
        modifier = modifier
    )
}

@Preview
@Composable
private fun DescriptionPrev() {
    Descriprion(text = "Войдите, чтобы пользоваться функциями\nприложения")
}