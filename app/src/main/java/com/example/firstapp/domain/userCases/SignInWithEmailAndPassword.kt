package com.example.firstapp.domain.userCases

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

class SignInWithEmailAndPassword(private val auth: FirebaseAuth){

  suspend operator fun invoke(email:String, password: String): Result<FirebaseUser>?{
   return try {
      val task = auth.createUserWithEmailAndPassword(email, password).await()
      Result.success(task.user) as Result<FirebaseUser>?
    }catch (ex: Exception){
      Result.failure(ex)
    }
  }
}