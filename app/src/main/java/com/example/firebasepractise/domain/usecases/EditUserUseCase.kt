package com.example.firebasepractise.domain.usecases

import com.example.firebasepractise.domain.model.User
import com.example.firebasepractise.domain.repository.IRepository

class EditUserUseCase(private val repo: IRepository) {
    suspend operator fun invoke(user: User)
    {
        repo.editUser(user)
    }
}