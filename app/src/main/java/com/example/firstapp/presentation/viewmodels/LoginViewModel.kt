package com.example.firstapp.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapp.domain.userCases.SignInWithEmailAndPassword
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

//Crear un viewModel
class LoginViewModel : ViewModel() {

    //LiveData
    private var _message = MutableLiveData<String>(" ") //esta variable va a ser la escuchada desde el login
    val message: LiveData<String> get() = _message
    private var _isAuthenticate = MutableLiveData<Boolean>(false)
    val isAuthenticate: LiveData<Boolean> get() = _isAuthenticate

    fun signInWithEmailAndPassword(
        auth: FirebaseAuth,
        email: String,
        password: String
    ) { // solo recibe parametros var message: String?=null


        val signIn = SignInWithEmailAndPassword(auth)


        viewModelScope.launch {
            signIn(email, password)
                ?.onSuccess { user ->
                    //isAuthenticate.postValue(true)
                    _message.postValue("Bienvenido ${user?.email} a nuestra app")
                }

                ?.onFailure { ex ->
                    _message.postValue(ex.localizedMessage)
                }
        }
    }

    fun saveUser(email: String, password: String,auth: FirebaseAuth){
            Log.d("TAG","Grabando Usuario")
        //_message.postValue("Usuario guardado con exito")
        _isAuthenticate.postValue(true)
    }
}