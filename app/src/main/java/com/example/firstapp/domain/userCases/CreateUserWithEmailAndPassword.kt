package com.example.firstapp.domain.userCases

import com.example.firstapp.domain.entities.UserUIEntity
import com.example.firstapp.domain.repository.UsersRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class CreateUserWithEmailAndPassword (private val usersRepository: UsersRepository) {
    suspend operator fun invoke(email: String,password: String): Result<FirebaseUser>?{
           var result: Result<FirebaseUser>? =null
            val users = listOf<UserUIEntity>(
                UserUIEntity(email,null,null,"123",password
                    ,"Jairo","Andrade","",null)
            )
            val task =usersRepository.saveUsers(users)
                .onSuccess {task ->
                val user = task?.user
                result = Result.success(user) as Result<FirebaseUser>?
            }
                .onFailure {ex ->
                   result = Result.failure(ex)
                }
            return result
    }
}