package com.example.myapplicatione.ui.theme.components

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplicatione.ui.theme.Black
import com.example.myapplicatione.ui.theme.InputBG
import com.example.myapplicatione.ui.theme.Placeholder
import com.example.myapplicatione.ui.theme.Trans

@Composable
fun OutlineTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    label: String,
    visualTransformation: VisualTransformation,
    trailingIcon: @Composable (() -> Unit)? = {

    },
    modifier: Modifier = Modifier

) {
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Text(
            text = label,
            color = Placeholder,
            fontSize = 14.sp,
            fontWeight = FontWeight.W400,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(5.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = {Text(text = placeholder, fontSize = 15.sp, lineHeight = 20.sp, fontWeight = FontWeight.W400, color = Placeholder)},
            shape = RoundedCornerShape(10.dp),
            visualTransformation = visualTransformation,
            trailingIcon = trailingIcon,

            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = InputBG,
                focusedTextColor = Black,
                unfocusedContainerColor = InputBG,
                unfocusedTextColor = Placeholder,
                unfocusedBorderColor = Trans,
                focusedBorderColor = Trans,

            ),
            modifier = modifier
                .fillMaxWidth()
                .height(56.dp)

        )
    }
}

@Preview
@Composable
private fun OutlineTextFieldPrev() {
    OutlineTextField(value = "Привет", onValueChange = {}, placeholder = "example.com", label = "Вход по email", visualTransformation = VisualTransformation.None)
}