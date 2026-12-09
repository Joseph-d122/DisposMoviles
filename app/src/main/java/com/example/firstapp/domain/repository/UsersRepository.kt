package com.example.firstapp.domain.repository

import com.example.firstapp.data.local.repository.AppDataBase
import com.example.firstapp.data.local.entities.UserDBEntity
import com.example.firstapp.data.mappers.toUserDBEntity
import com.example.firstapp.data.mappers.toUserUIEntity
import com.example.firstapp.data.network.repositories.UserAPIRepository
import com.example.firstapp.domain.entities.UserUIEntity
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class UsersRepository(
    private val db: AppDataBase,
    private val api: UserAPIRepository
) {

    suspend fun saveUsers(users: List<UserUIEntity>): String = coroutineScope {
        val items = mutableListOf<UserDBEntity>()
        return@coroutineScope try {
            users.forEach {
                items.add(it.toUserDBEntity())
            }
            val deferred = async {
                db.UserDBDao().insertUser(items.toList())
            }
            deferred.await()
            "Proceso terminado con exito"
        } catch (ex: Exception) {
            ex.message!!
        }
    }

    /* TODO: Complete el codigo para que funcione como un repositorio.
    *  Debe llamarse inicialmente a la base de datos, si no hay datos
    *  deben obtenerse de la API. Además, se debe devolver un objeto
    *  que permita el control de errores (Result). No debe guardar en
    *  la base local.
    */

    suspend fun getAllUsers(): {
        var items = mutableListOf<UserUIEntity>()

        return items
    }

}