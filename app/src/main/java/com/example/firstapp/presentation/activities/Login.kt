package com.example.firstapp.presentation.activities

import android.R.id.message
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.firstapp.data.local.repository.AppDataBase
import com.example.firstapp.data.network.repositories.FireStoreRepository
import com.example.firstapp.data.network.repositories.UserAPIRepository
import com.example.firstapp.databinding.ActivityLoginBinding
import com.example.firstapp.domain.repository.UsersRepository
import com.example.firstapp.domain.userCases.CreateUserWithEmailAndPassword
import com.example.firstapp.domain.userCases.SaveUserCollection
import com.example.firstapp.domain.userCases.SignInWithEmailAndPassword
import com.example.firstapp.presentation.viewmodels.LoginViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch
import kotlin.getValue

class Login : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var  db : FirebaseFirestore

    //nunca puede ser modificable, creada al inicio
    private val loginViewModel: LoginViewModel by viewModels ()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

          binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initListeners()
        auth = Firebase.auth
        db = Firebase.firestore
    }

    override fun onStart() {
        super.onStart()
        var currentUser = auth.currentUser
        if (currentUser!=null){
            Snackbar.make(binding.txtUser,"Bienvenido ${currentUser} al aplicativo", Snackbar.LENGTH_LONG)
        }
    }

    fun initObservers(){
        loginViewModel.message.observe(this){valor->
            MaterialAlertDialogBuilder(this)
                .setTitle("Error")
                .setMessage(valor)
                .setCancelable(true)
                .setPositiveButton("ok"){id, _ ->
                    dialog.dismiss()
                }
                .setNegativeButton("Cancelar"){_,_ ->
                    dialog.cancel()
                }
                .setNeutralButton("No hace nada"){_,_ ->
                    Toast.makeText(this,
                        "No hace nada",
                        Toast.LENGTH_LONG)
                }
                .show()
            //Snackbar.make(
            //                binding.txtUser,
            //                valor,
            //                Snackbar.LENGTH_LONG
            //            ).show()
        }

        loginViewModel.isAuthenticate.observe(this){
            loginViewModel.isAuthenticate.observe(this){
                if(it){
                    var intent= Intent(this, MainActivity::class.java)
                    startActivity(intent)
                }

            }
        }
    }

    fun initListeners() {
        binding.boton1.setOnClickListener {

            loginViewModel.signInWithEmailAndPassword(auth=auth,
                email=binding.txtUser.text.toString(),
                password = binding.txtPass.text.toString())

            loginViewModel.saveUser("","",auth)

//            lifecycleScope.launch{
//                val call=SignInWithEmailAndPassword(auth)
//                call(binding.txtUser.toString(),binding.txtPass.toString())
//
//                    ?.onSuccess { user ->
//                        var email =""
//                        if (user ==null)
//                            email = "example@example.com"
//
//                        Snackbar.make(binding.txtUser,email, Snackbar.LENGTH_LONG).show() }
//
//                    ?.onFailure { ex-> Snackbar.make(binding.txtUser,ex.message.toString(), Snackbar.LENGTH_LONG).show() }
//            }
        //    val loginModel = LoginModel()
//
//            val username = binding.txtUser.text.toString()
//            val password = binding.txtPass.text.toString()
//
//            if (loginModel.checkLogin(username, password)) {
//
//                var mainIntent = Intent(
//                    this,
//                    MainActivity::class.java
//                )
//
//                val isAdmin = binding.switchAdmin.isChecked
//                Log.d("FISTAPP", isAdmin.toString())
//
//                mainIntent.putExtra("isAdmin", isAdmin)
//                startActivity(mainIntent)
//
//
//
//
//            } else {
//                Snackbar.make(
//                    binding.txtUser,
//                    "Usuario/Password incorrecto",
//                    Snackbar.LENGTH_LONG
//                ).show()
//            }
        }

        binding.botonRegistrar.setOnClickListener {
            lifecycleScope.launch {
              val call= CreateUserWithEmailAndPassword(UsersRepository(
                  AppDataBase.getInstanceDB(this@Login),
                  UserAPIRepository,
                  this@Login,
                  auth
              ))
                call(binding.txtUser.toString(),binding.txtPass.toString())

                    ?.onSuccess {
                        Snackbar.make(binding.txtUser,"Se ha iniciado con exito", Snackbar.LENGTH_LONG).show()
                    }
                    ?.onFailure {ex ->
                        Snackbar.make(binding.txtUser,ex.message.toString(), Snackbar.LENGTH_LONG).show()
                    }
            }

        }

        binding.btnFirebase.setOnClickListener {
            lifecycleScope.launch {
           val call = SaveUserCollection(FireStoreRepository(db))
            call.invoke("Prueba@prueba.com","123456")
            }
        }
    }
    private fun updateUI(){
        binding.txtUser.text?.clear()
        binding.txtPass.text?.clear()
    }
 }