package com.example.firebasepractise.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebasepractise.UiState
import com.example.firebasepractise.domain.model.User
import com.example.firebasepractise.domain.usecases.UserUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(val userUseCases: UserUseCases): ViewModel() {


    private val _usersState = MutableStateFlow<UiState>(UiState.Loading)

    init {
        getUser()
    }
    val usersState = _usersState.asStateFlow()
    fun getUser(){
        viewModelScope.launch {
            userUseCases.getUserUseCase(onSuccess = {
                Log.d("TAG", "getUser: ${it.size}")
                _usersState.value = UiState.Success(it)
            }, onError = {
                _usersState.value = UiState.Error(it)
            })
        }
    }

    fun addUser(user: User){
        viewModelScope.launch {
            _usersState.value = UiState.Loading
            try {
                userUseCases.addUserUseCase(user)
            }
            catch (e:Exception){
                _usersState.value = UiState.Error("${e.message} Error")

            }

        }
    }

    fun editUser(user: User)
    {
        viewModelScope.launch {

            try {
                userUseCases.editUserUseCase(user)
            }
            catch (e: Exception){
                _usersState.value = UiState.Error("${e.message} Error")
            }

        }
    }

    fun deleteUser(userId:String)
    {
        viewModelScope.launch {

            try {
                userUseCases.deleteUserUseCase(userId)
            }
            catch (e: Exception){
                _usersState.value = UiState.Error("${e.message} Error")
            }

        }

    }

}