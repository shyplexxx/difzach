package com.example.myapplicatione.ui.theme.components

import android.text.util.Linkify
import androidx.collection.objectIntMap
import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.myapplicatione.ui.theme.Accent

@Composable
fun Link(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontWeight = FontWeight.W400,
        fontSize = 15.sp,
        lineHeight = 20.sp,
        color = Accent,
        modifier = modifier.clickable(onClick = onClick)
    )
}

@Preview
@Composable
private fun LinkPrev() {
    Link(text = "Нет аккаунта, зарегистрируйтесь!", onClick = {})
}