package com.example.myapplicatione.ui.theme.components

import android.icu.text.CaseMap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplicatione.R
import com.example.myapplicatione.ui.theme.Black

@Composable
fun Title(text: String, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment =Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.b99470edc2c46c1c88efdef23c251a15048888f1),
            contentDescription = "",
            modifier = modifier.size(28.dp)
        )

        Text(
            text = text,
            fontSize = 24.sp,
            lineHeight = 28.sp,
            fontWeight = FontWeight.W700,
            color = Black

        )

    }

}

@Preview
@Composable
private fun TitlePrev() {
    Title(text = "Добро пожаловать")
}