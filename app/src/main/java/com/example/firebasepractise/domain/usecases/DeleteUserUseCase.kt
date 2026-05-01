package com.example.firebasepractise.domain.usecases

import com.example.firebasepractise.domain.repository.IRepository

class DeleteUserUseCase(val repo: IRepository) {

    suspend operator fun invoke(userId:String)
    {
        repo.deleteUser(userId)
    }

}