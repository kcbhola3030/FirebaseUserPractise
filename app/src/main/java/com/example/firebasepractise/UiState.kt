package com.example.firebasepractise

import com.example.firebasepractise.domain.model.User

sealed class UiState {

    object Loading: UiState()
    data class Success(val user: List<User>): UiState()
    data class Error(val message: String): UiState()

}