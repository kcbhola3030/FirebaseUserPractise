package com.example.firebasepractise.domain.usecases

import javax.inject.Inject

class UserUseCases @Inject constructor(
    val addUserUseCase: AddUserUseCase,
    val getUserUseCase: GetUserUseCase,
    val editUserUseCase: EditUserUseCase,
    val deleteUserUseCase: DeleteUserUseCase
)