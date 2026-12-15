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
fun RegisterScreen(navController: NavController,userViewModel: UserViewModel = hiltViewModel()){
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("")}
    var checkpassword by remember { mutableStateOf("") }
    var alertPass by remember { mutableStateOf(false) }
    var alertEmpty by remember { mutableStateOf(false) }
    var sameUser by remember { mutableStateOf(false) }
    Box(
        modifier = Modifier
            .imePadding()
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ){
        Column(horizontalAlignment = Alignment.CenterHorizontally)
        {
            TitleText(
                text = "Sign In",
                modifier = Modifier
            )

            Spacer(modifier = Modifier.padding(10.dp))

            NameTextField(
                placeholder = "Enter Your UserName",
                value = name,
                onValueChange = {name = it},
                onFocusChanged = { name = ""}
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

            PasswordTextField(
                placeholder = "Enter Your Password",
                value = checkpassword,
                onValueChange = {checkpassword = it},
                onFocusChanged = {checkpassword = ""}
            )

            Spacer(modifier = Modifier.padding(10.dp))

            ClickableText(
                text = "Do you have an account?",
                clickable = {
                    navController.navigate("loginscreen")
                }
            )

            Spacer(modifier = Modifier.padding(10.dp))

            Buttons(
                onClick = {
                    if(name.isBlank() || password.isBlank() || email.isBlank() || checkpassword.isBlank()){
                        alertEmpty = true
                    } else {
                        if (password != checkpassword) {
                            alertPass = true
                        } else {
                            userViewModel.register(
                                name,email,password,
                                onSuccess = {
                                    navController.navigate("homescreen"){
                                        popUpTo(0) { inclusive = true }
                                    }
                                            },
                                onFail = {sameUser = true}
                            )
                        }
                    }
                },
                text = "Register"
            )
        }
    }
    if(alertEmpty){
        SignAlertDialog(
            onDismissRequest = { alertEmpty = false },
            title = "Warning!",
            text = "Please fill in all empty fields.",
            accepttext = "I Will Do IT!"
        )
    }
    if (alertPass) {
        SignAlertDialog(
            onDismissRequest = { alertPass = false },
            title = "Warning!",
            text = "The entered passwords are not the same.",
            accepttext = "Okay"
        )
    }
    if(sameUser) {
        SignAlertDialog(
            onDismissRequest = { sameUser = false },
            title = "Warning!",
            text = "There are users registered with this email address.",
            accepttext = "Okay"
        )
    }
}