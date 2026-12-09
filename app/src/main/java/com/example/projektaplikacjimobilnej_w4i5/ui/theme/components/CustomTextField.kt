package com.example.projektaplikacjimobilnej_w4i5.ui.theme.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projektaplikacjimobilnej_w4i5.model.FormError

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    label: String,
    error: FormError = FormError.None

) {
    val isError = error != FormError.None

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        isError = isError,
        supportingText = {
            if (isError) {
                Text(
                    text = error.asString(),
                    color = Color.Red,
                    fontSize = 12.sp
                )
            }
        },
        placeholder = {
            Text(
                text = placeholder,
                color = Color.Gray,
                fontSize = 15.sp,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        label = {
            Text(
                text = label,
                color = Color.Gray,
                fontSize = 15.sp,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            errorContainerColor = Color.White,
            focusedBorderColor = Colors.Primary,
            unfocusedBorderColor = Colors.Primary,
            errorBorderColor = Color.Red,
        )
    )
}