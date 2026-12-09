package com.example.firstapp.domain.userCases

import android.content.Context
import com.example.firstapp.data.local.repository.AppDataBase
import com.example.firstapp.data.network.repositories.UserAPIRepository
import com.example.firstapp.domain.entities.UserUIEntity
import com.example.firstapp.domain.repository.UsersRepository
import com.google.firebase.auth.FirebaseAuth

class GetAllUsersUserCase(private val context: Context,private val auth: FirebaseAuth) {

    suspend fun invoke(): List<UserUIEntity> =
        UsersRepository(
            db = AppDataBase.getInstanceDB(context),
            api = UserAPIRepository,
            context = context,
            auth
        ).getAllUsers()

}