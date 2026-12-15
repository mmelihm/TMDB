package com.example.tmdb.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun AlertDialogs(
    onDismissRequest: ()-> Unit,
    title: String,
    text: String,
    onConfirm: ()-> Unit
){
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(title)},
        text = { Text(text)},
        confirmButton = {
            TextButton(onClick = {
                onConfirm()
            })
            {
                Text("Yes")
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismissRequest() } )
            {
                Text("No")
            }
        }
    )
}