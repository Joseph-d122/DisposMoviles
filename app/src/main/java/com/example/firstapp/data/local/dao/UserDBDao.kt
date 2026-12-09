package com.example.firstapp.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import com.example.firstapp.data.local.entities.UserDBEntity


@Dao
interface UserDBDao {

    @Query("select * from UserDBEntity")
    suspend fun getAllUsers(): List<UserDBEntity>

    @Query
    suspend fun insertUser(us: List<UserDBEntity>
    )

}