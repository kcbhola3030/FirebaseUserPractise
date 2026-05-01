package com.example.firebasepractise.domain.usecases

import com.example.firebasepractise.domain.model.User
import com.example.firebasepractise.domain.repository.IRepository

class GetUserUseCase(private val repo: IRepository) {
    suspend operator fun invoke(onSuccess:(List<User>)-> Unit, onError: (String) -> Unit)
    {
        repo.getUser(onSuccess, onError )
    }

}