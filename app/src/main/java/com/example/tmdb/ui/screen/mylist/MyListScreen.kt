package com.example.tmdb.ui.screen.mylist

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.tmdb.ui.components.AlertDialogs
import com.example.tmdb.ui.components.ExitHome
import com.example.tmdb.ui.screen.movietv.MovieTvImageName
import com.example.tmdb.ui.components.TitleText
import com.example.tmdb.ui.components.NavigateScreen
import com.example.tmdb.ui.screen.sign.UserViewModel

@SuppressLint("SuspiciousIndentation")
@Composable
fun MyListScreen(
    navController: NavController,
    myListViewModel: MyListViewModel = hiltViewModel(),
    userViewModel: UserViewModel = hiltViewModel()
){

    var userDelete by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    var logOut by remember { mutableStateOf(false) }

    LaunchedEffect(true) {
        myListViewModel.getMyList()
    }
    ExitHome(navController)
    val myLists = myListViewModel.myList.value
    val myListGridState = rememberLazyGridState()
        Scaffold(
            bottomBar = {
                NavigateScreen(navController)
            },
            topBar = {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding(),
                    contentAlignment = Alignment.Center
                ) {
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        TitleText(text = "My List", modifier = Modifier)
                        Column {
                            Icon(
                                imageVector = Icons.Filled.AccountBox,
                                contentDescription = "",
                                modifier = Modifier.clickable {
                                    expanded = true
                                }
                            )
                            DropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Delete Account!") },
                                    onClick = { userDelete = true }
                                )
                                DropdownMenuItem(
                                    text = { Text("Log-Out") },
                                    onClick = { logOut = true }
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = MaterialTheme.colorScheme.background)
                    .padding(innerPadding)
            ) {
                Column {
                    Box {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            state = myListGridState,
                            contentPadding = PaddingValues(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(myLists) { myLists ->
                                MovieTvImageName(
                                    id = myLists.movieTvId,
                                    isMovie = myLists.media_type == "movie",
                                    navController = navController
                                )
                            }
                        }
                    }
                }
            }

        }
    if (userDelete){
        AlertDialogs(
            onDismissRequest = {userDelete = false},
            title = "Warning!",
            text = "Do you want to delete your account?",
            onConfirm = {
                expanded = false
                userDelete = false
                userViewModel.deleteUser()
                navController.navigate("registerscreen") {
                    popUpTo(0) { inclusive = true }
                }
            }
        )
    }
    if(logOut){
        AlertDialogs(
            onDismissRequest = {logOut = false},
            title = "Warning!",
            text = "Do you want to log out?",
            onConfirm = {
                expanded = false
                logOut = false
                userViewModel.logout()
                navController.navigate("loginscreen") {
                    popUpTo(0) { inclusive = true }
                }
            }
        )
    }
}
