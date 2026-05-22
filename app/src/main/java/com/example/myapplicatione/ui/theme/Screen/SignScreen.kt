package com.example.myapplicatione.ui.theme.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplicatione.ui.theme.White
import com.example.myapplicatione.ui.theme.components.Descriprion
import com.example.myapplicatione.ui.theme.components.OutlineTextField
import com.example.myapplicatione.ui.theme.components.Title
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.VisualTransformation
import com.example.myapplicatione.ui.theme.components.Link
import com.example.myapplicatione.ui.theme.components.PrimaryButton

@Composable
fun SignScreen(modifier: Modifier = Modifier) {
    var emailText by remember{ mutableStateOf("") }
    var passwd by remember { mutableStateOf("") }
    var flag = emailText.isNotEmpty() && passwd.isNotEmpty()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(White)
            .padding(horizontal = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Spacer(modifier = modifier.weight(1f))

        Title(text = "Добро пожаловать")

        Spacer(modifier = Modifier.height(12.dp))

        Descriprion(text = "Войдите, чтобы пользоваться функциями\nприложения",
            modifier.fillMaxWidth()
        )

        Spacer(modifier = modifier.weight(0.6f))

        OutlineTextField(
            value = emailText,
            onValueChange = {emailText = it},
            placeholder = "example.com",
            label = "Вход с email",
            visualTransformation = VisualTransformation.None
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlineTextField(
            value = passwd,
            onValueChange = {passwd = it},
            placeholder = "********",
            label = "Пароль",
            visualTransformation = VisualTransformation.None,

            trailingIcon = {Icon( painter = painterResource(id = com.example.myapplicatione.R.drawable.vector), contentDescription = "")}
        )

        Spacer(modifier = modifier.weight(0.4f))

        PrimaryButton(
            onClick = {},
            text = "Далее",
            enabled = flag
        )

        Spacer(modifier = Modifier.height(20.dp))

        Link(text = "Нет аккаунта? Зарегситрируйтесь", onClick = {})

        Spacer(modifier = Modifier.height(8.dp))
        Link(text = "Забыли пароль?", onClick = {})

        Spacer(modifier = modifier.weight(1.4f))





    }
}

@Preview(device = "id:pixel_9_pro")
@Composable
private fun SignScreenPrev() {
    SignScreen()
}