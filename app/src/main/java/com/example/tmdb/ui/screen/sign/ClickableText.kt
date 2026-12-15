package com.example.tmdb.ui.screen.sign

import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun ClickableText(
    text: String,
    clickable: ()-> Unit
){
    Text(
        text = text,
        fontSize = 14.sp,
        modifier = Modifier.clickable(
            onClick = clickable
        ),
        color = MaterialTheme.colorScheme.onBackground
    )
}