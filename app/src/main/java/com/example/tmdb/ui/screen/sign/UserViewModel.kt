package com.example.tmdb.ui.screen.sign

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.User
import com.example.tmdb.data.UserDao
import com.example.tmdb.ui.screen.CurrentUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor( private val userDao: UserDao): ViewModel() {

    fun deleteUser(){
        CurrentUser.currentUser?.let { user ->
            viewModelScope.launch {
                userDao.deleteUser(user)
            }
        }
    }
    fun register(name: String,email:String, password: String, onSuccess: ()-> Unit, onFail: ()-> Unit){
        viewModelScope.launch {
            if(userDao.register(email)==null) {
                val newUser = User(name = name, email = email, password = password)
                val newUserId = userDao.insertUser(newUser)
                CurrentUser.currentUser = newUser.copy(userId = newUserId.toInt())
                onSuccess()
            } else {
                onFail()
            }
        }
    }
    fun login(email: String,password: String, onSuccess: () -> Unit, onUnKnowUser: ()->Unit){
        viewModelScope.launch {
            val user = userDao.login(email,password)
            if(user==null){
                onUnKnowUser()
            }else{
                CurrentUser.currentUser = user
                onSuccess()
            }
        }
    }
}