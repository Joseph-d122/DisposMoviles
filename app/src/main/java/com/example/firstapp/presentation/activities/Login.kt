package com.example.firstapp.presentation.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.firstapp.databinding.ActivityLoginBinding
import com.example.firstapp.presentation.viewmodels.LoginViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase

class Login : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var  db : FirebaseFirestore

    //View Model
    private val loginViewModel: LoginViewModel by viewModels() //by viewModel ancla al sitio de vida de la activity


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

          binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)


        auth = Firebase.auth
        db = Firebase.firestore
        initListeners()
        initObservers()
    }

    override fun onStart() {
        super.onStart()
        var currentUser = auth.currentUser
        if (currentUser!=null){
            Snackbar.make(binding.txtUser,"Bienvenido ${currentUser} al aplicativo", Snackbar.LENGTH_LONG)
        }
    }

    //funcion para livedata aqui va as er escuchada
    fun initObservers() {

        loginViewModel.message.observe(this) //aqui this porque la activity se le pasa su propio contexto
        { valor ->
            //Ahora con Alert dialog

            MaterialAlertDialogBuilder(this)
                .setTitle("Error")
                .setMessage(valor)
                .setCancelable(true)
                .setPositiveButton("OK") { dialog, _ ->
                    dialog.dismiss()
                }
                .setNegativeButton("Cancelar") { dialog, _ ->
                    dialog.cancel()
                }
                .setNeutralButton("No hace nada") { _, _ ->
                    Toast.makeText(
                        this,
                        "No hago nada",
                        Toast.LENGTH_LONG
                    ).show()
                }
                .show()

//            AlertDialog.Builder(this)
//                .setTitle("Error")
//                .setMessage(valor)
//                .setCancelable(true)
//                .show()

//            Snackbar.make(
//                binding.txtUser,
//                valor,
//                Snackbar.LENGTH_LONG
//            )
//                .show()
        }

        loginViewModel.isAuthenticate.observe(this){
            var intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }


    fun initListeners() {


        binding.boton1.setOnClickListener {
            loginViewModel.signInWithEmailAndPassword(
                auth,
                binding.txtUser.text.toString(),
                binding.txtPass.text.toString()
            )
        }


    }


    private fun updateUI() {
        binding.txtUser.text?.clear()
        binding.txtPass.text?.clear()
    }
}
