package com.example.firstapp.domain.userCases

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class SignInWithEmailAndPassword (private val auth: FirebaseAuth){
    suspend operator fun invoke(emal:String,passowrd: String): Result<FirebaseUser>?{
       return try {
           val task=  auth.signInWithEmailAndPassword(emal, passowrd)
              .await()
            Result.success(task.user) as Result<FirebaseUser>?
      }catch (ex: Exception){
          Result.failure(ex)
      }

    }
}