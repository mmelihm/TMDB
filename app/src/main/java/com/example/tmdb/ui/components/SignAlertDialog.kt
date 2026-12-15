package com.example.tmdb.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun SignAlertDialog(
    onDismissRequest: ()-> Unit,
    title: String,
    text: String,
    accepttext: String
){
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(title) },
        text = { Text(text)},
        confirmButton = {
            TextButton(onClick = onDismissRequest) {
                Text(accepttext)
            }
        }
    )
}