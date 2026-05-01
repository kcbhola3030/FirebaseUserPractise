package com.example.firebasepractise.data.repository

import com.example.firebasepractise.domain.model.User
import com.example.firebasepractise.domain.repository.IRepository
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class RepositoryImpl(database: FirebaseDatabase): IRepository {

    private val userRef = database.getReference("users")
    override suspend fun getUser(onSuccess: (List<User>)-> Unit,onError:(String)->Unit) {
        userRef.addValueEventListener(object: ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val users = snapshot.children.mapNotNull {
                    it.getValue(User::class.java)
                }
                onSuccess(users)
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error.message)
            }
        })
    }

    override suspend fun addUser(user: User) {
        val userId = userRef.push().key ?: return
        userRef.child(userId).setValue(
            user.copy(id= userId)
        )
    }

    override suspend fun editUser(user: User) {
        userRef.child(user.id).setValue(user)
    }

    override suspend fun deleteUser(userId: String) {
        userRef.child(userId).removeValue()
    }


}