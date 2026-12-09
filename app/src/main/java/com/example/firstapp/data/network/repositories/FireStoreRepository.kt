package com.example.firstapp.data.network.repositories

import android.util.Log
import com.example.firstapp.domain.entities.UserUIEntity
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FireStoreRepository(private val db: FirebaseFirestore) {
    suspend fun saveData(user: UserUIEntity,collection: FireStoreRepositoryCollections){
        db.collection(collection.toString())
            .add(user)
            .await()
    }
    suspend fun getData(){
        db.collection("users")
            .get()
            .await()
    }
    enum class FireStoreRepositoryCollections{
        users,products
    }
}