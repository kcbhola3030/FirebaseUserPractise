package com.example.firebasepractise.domain.repository

import com.example.firebasepractise.domain.model.User

interface IRepository {

    suspend fun getUser(onSuccess: (List<User>)-> Unit,onError:(String)->Unit)

    suspend fun addUser(user: User)

    suspend fun editUser(user:User)

    suspend fun deleteUser(userId:String)
}