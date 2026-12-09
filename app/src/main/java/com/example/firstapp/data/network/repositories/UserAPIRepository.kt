package com.example.firstapp.data.network.repositories

import com.example.firstapp.data.network.endpoints.UserAPIEndpoints
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// TODO: "Corregir lo necesario para que funcione el proyecto
class UserAPIRepository {

    val execute: UserAPIEndpoints by lazy {

        Retrofit.Builder()
            .baseUrl("https://randomuser.me/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UserAPIEndpoints::class.java)
    }
}