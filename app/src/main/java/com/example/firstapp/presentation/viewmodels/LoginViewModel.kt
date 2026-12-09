package com.example.firstapp.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstapp.domain.userCases.SignInWithEmailAndPassword
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
  var _message = MutableLiveData<String>("")
  val message: LiveData<String> get() = _message
  var _isAuthenticate= MutableLiveData<Boolean>(false)
  val isAuthenticate: LiveData<Boolean> get()=_isAuthenticate

  fun signInWithEmailAndPassword(
    auth: FirebaseAuth,
    email: String,
    password: String
  ) {
    val signIn = SignInWithEmailAndPassword(auth)

    viewModelScope.launch {
      signIn(email = email, password = password)
        .onSuccess { us ->
          isAuthenticate.postValue(true)
          _message.value = "Bienvenidos ${us?.email} a nuestra app"
        }
        .onFailure { er ->
          _message.value = er.localizedMessage ?: "Error desconocido"
        }
    }
  }

  fun saveUser(email:String,password:String,auth: FirebaseAuth){
    Log.d("TAG","Grabando Usuario")
    _isAuthenticate
  }
}