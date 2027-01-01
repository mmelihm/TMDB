package com.example.tmdb.ui.screen.sign

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.PasswordHasher
import com.example.tmdb.data.User
import com.example.tmdb.data.UserDao
import com.example.tmdb.ui.screen.CurrentUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor( private val userDao: UserDao): ViewModel() {

    fun deleteUser(){
        val user = CurrentUser.currentUser ?: return
        CurrentUser.currentUser = null
        viewModelScope.launch {
            userDao.deleteUser(user)
        }
    }

    fun logout() {
        CurrentUser.currentUser = null
    }

    fun register(name: String,email:String, password: String, onSuccess: ()-> Unit, onFail: ()-> Unit){
        viewModelScope.launch {
            val normalizedEmail = email.trim()
            if(userDao.getUserByEmail(normalizedEmail)==null) {
                val passwordHash = withContext(Dispatchers.Default) {
                    PasswordHasher.hash(password)
                }
                val newUser = User(
                    name = name.trim(),
                    email = normalizedEmail,
                    password = passwordHash
                )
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
            val user = userDao.getUserByEmail(email.trim())
            val passwordMatches = user?.let {
                withContext(Dispatchers.Default) {
                    PasswordHasher.verify(password, it.password)
                }
            } ?: false
            if(user == null || !passwordMatches){
                onUnKnowUser()
            }else{
                val authenticatedUser = if (!PasswordHasher.isHashed(user.password)) {
                    val upgradedPassword = withContext(Dispatchers.Default) {
                        PasswordHasher.hash(password)
                    }
                    val upgradedUser = user.copy(password = upgradedPassword)
                    userDao.updateUser(upgradedUser)
                    upgradedUser
                } else {
                    user
                }
                CurrentUser.currentUser = authenticatedUser
                onSuccess()
            }
        }
    }
}