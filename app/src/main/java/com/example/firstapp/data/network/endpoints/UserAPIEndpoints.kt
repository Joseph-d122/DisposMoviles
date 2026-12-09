package com.example.firstapp.data.network.endpoints

import com.example.firstapp.data.network.entities.RandomUser
import retrofit2.http.GET

interface UserAPIEndpoints {

    /* TODO: Poner como parámetro que venga desde el Caso de uso
     * El parámetro se llama "results"
     */
    @GET("api/")
    suspend fun getOneUsersRandom(results : Int) : RandomUser

}