package com.example.tmdb.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tmdb.R
import com.example.tmdb.ui.components.Buttons
import com.example.tmdb.ui.components.TitleText

@Composable
fun SplashScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            TitleText(text = "Welcome", modifier = Modifier)
            Image(
                painter = painterResource(id = R.mipmap.logo),
                contentDescription = "",
                modifier = Modifier
                    .padding(horizontal = 90.dp, vertical = 5.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(47.dp)),
                contentScale = ContentScale.Fit
            )
            Buttons(
                onClick = {
                    navController.navigate("loginscreen")
                },
                text = "Login"
            )
            Buttons(
                onClick = {
                    navController.navigate("registerscreen")
                },
                text = "Sign In"
            )
        }
    }
}