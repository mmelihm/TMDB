package com.example.tmdb.ui.screen.sign

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.tmdb.ui.components.Buttons
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.components.SignAlertDialog

@Composable
fun LoginScreen(navController: NavController,userViewModel : UserViewModel = hiltViewModel()){
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("")}
    var alertEmpty by remember { mutableStateOf(false) }
    var userAlert by remember { mutableStateOf(false) }
    Box(modifier = Modifier
        .background(color = MaterialTheme.colorScheme.background)
        .fillMaxSize()
        .imePadding(),
        contentAlignment = Alignment.Center,

    ){
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            TitleText(
                text = "Login",
                modifier = Modifier
            )

            Spacer(modifier = Modifier.padding(10.dp))

            EmailTextField(
                placeholder = "Enter Your Email",
                value = email,
                onValueChange = {email = it},
                onFocusChanged = {email = ""}
            )

            Spacer(modifier = Modifier.padding(10.dp))

            PasswordTextField(
                placeholder = "Enter Your Password",
                value = password,
                onValueChange = {password = it},
                onFocusChanged = {password = ""}
            )

            Spacer(modifier = Modifier.padding(10.dp))

            ClickableText(
                text = "Forgot password?",
                clickable = {}
            )

            Spacer(modifier = Modifier.padding(10.dp))

            Buttons(
                onClick = {
                    if (email.isNotBlank()||password.isNotBlank()){
                        userViewModel.login(
                            email,password,
                            onSuccess = {
                                navController.navigate("homescreen"){
                                    popUpTo(0) { inclusive = true }
                                }
                                        },
                            onUnKnowUser = {userAlert = true}
                        )
                    }else {
                        alertEmpty = true
                    }
                },
                text = "Login"
            )

            Spacer(modifier = Modifier.padding(10.dp))

            ClickableText(
                text = "New user? SignUp",
                clickable = {
                    navController.navigate("registerscreen")
                }
            )
        }
    }
    if (alertEmpty) {
        SignAlertDialog(
            onDismissRequest = { alertEmpty = false },
            title = "Warning!",
            text = "Please fill in all empty fields.",
            accepttext = "I Will Do IT!"
        )
    }

    if (userAlert) {
        SignAlertDialog(
            onDismissRequest = { userAlert = false },
            title = "Warning!",
            text = "User can't be find or Wrong password!",
            accepttext = "I will Sign In"
        )
    }
}