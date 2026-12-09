package com.example.firstapp.domain.repository

import android.content.Context
import com.example.firstapp.data.local.repository.AppDataBase
import com.example.firstapp.data.local.entities.UserDBEntity
import com.example.firstapp.data.mappers.toUserDBEntity
import com.example.firstapp.data.mappers.toUserUIEntity
import com.example.firstapp.data.network.repositories.UserAPIRepository
import com.example.firstapp.domain.entities.UserUIEntity
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.tasks.await

class UsersRepository(
    private val db: AppDataBase,
    private val api : UserAPIRepository,
    private val context: Context,
    private val auth: FirebaseAuth
) {

    suspend fun saveUsers(users: List<UserUIEntity>): Result<AuthResult?> = coroutineScope{
        val items = mutableListOf<UserDBEntity>()
        var task: AuthResult? = null
        return@coroutineScope try {
            users.forEach {
                items.add(it.toUserDBEntity())
            }
            val defferred =  async{
                db.UserDBDao().insertUser(items.toList())

                //Crea el ususario en el firebase auth
                val task= auth.createUserWithEmailAndPassword(users[0].email.toString(),users[0].password.toString())
                    .await()
            }
            defferred.await()
            Result.success(task)
        }catch (e : Exception){
            Result.failure(e)
        }
    }

    suspend fun getAllUsers() : List<UserUIEntity> {
        var items = mutableListOf<UserUIEntity>()
        val usersList = AppDataBase.getInstanceDB(context).UserDBDao().getAllUsers()
        if (usersList.isEmpty()) {

            val newItems = mutableListOf<UserDBEntity>()
            val call = api.execute.getOneUsersRandom()

            if (call.results.isNotEmpty()) {
                call.results.forEach { item ->
                    items.add(item.toUserUIEntity())
                    newItems.add(item.toUserDBEntity())
                }
                db.UserDBDao().insertUser(newItems)
            }
        } else {
            usersList.forEach {
                items.add(it.toUserUIEntity())
            }
        }
        return items
    }

}