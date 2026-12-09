package com.example.firstapp.domain.userCases

import com.example.firstapp.domain.entities.UserUIEntity
import com.example.firstapp.domain.repository.UsersRepository

class SaveUserUserCase(val userRepository: UsersRepository) {

    suspend operator fun invoke(users: List<UserUIEntity>): String = userRepository.saveUsers(users)

}