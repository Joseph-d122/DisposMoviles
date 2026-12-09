package com.example.firstapp.domain.userCases

import com.example.firstapp.domain.entities.UserUIEntity
import com.example.firstapp.domain.repository.UsersRepository

class GetAllUsersUserCase(private val userRepository: UsersRepository) {

    /* TODO: Corregir el caso de uso.
     * El caso de uso dice que se debe obtener los datos
     * y mostar en consola la cantidad de datos que se han obtenido.
     * La cantidad de datos que deben ser recuperados son 34.
     */
    suspend operator fun invoke(): List<UserUIEntity> {
        userRepository.getAllUsers(34)
    }
}