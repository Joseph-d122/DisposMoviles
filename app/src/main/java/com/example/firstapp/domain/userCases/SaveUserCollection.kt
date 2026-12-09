package com.example.firstapp.domain.userCases

import com.example.firstapp.data.network.repositories.FireStoreRepository
import com.example.firstapp.domain.entities.UserUIEntity

class SaveUserCollection(private val fireStoreRepository: FireStoreRepository) {
   suspend operator fun invoke(email:String,password: String){
        fireStoreRepository.saveData(
            UserUIEntity(email,null,"","123",password
                ,"Brandon","Andrade",null,null),
            FireStoreRepository.FireStoreRepositoryCollections.users
        )
    }
}