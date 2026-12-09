
package com.example.firstapp.presentation.activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.firstapp.databinding.ActivityLoginBinding
import com.example.firstapp.domain.userCases.SignInWithEmailAndPassword
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.launch

class Login : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar Firebase
        auth = Firebase.auth

        initListeners()
    }

    override fun onStart() {
        super.onStart()

        val currentUser = auth.currentUser
        auth.signOut()

        if (currentUser != null) {
            Snackbar.make(
                binding.txtUser,
                "Usuario ya tiene una sesión iniciada",
                Snackbar.LENGTH_LONG
            ).show()
        }
    }

    fun initListeners() {

        // BOTÓN LOGIN
        binding.boton1.setOnClickListener {

            val email = binding.txtUser.text.toString().trim()
            val password = binding.txtPass.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Snackbar.make(
                    binding.txtUser,
                    "Ingrese usuario y contraseña",
                    Snackbar.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->

                    if (task.isSuccessful) {

                        Log.d("TAG", "signInWithEmail:success")

                        val user = auth.currentUser

                        updateUI(user)

                        Snackbar.make(
                            binding.txtUser,
                            "Inicio de sesión exitoso",
                            Snackbar.LENGTH_SHORT
                        ).show()

                        updateUI()

                        val mainIntent = Intent(
                            this,
                            MainActivity::class.java
                        )

                        startActivity(mainIntent)

                    } else {

                        Log.e(
                            "TAG",
                            "signInWithEmail:failure   ",
                            task.exception
                        )

                        Snackbar.make(
                            binding.txtUser,
                            task.exception?.localizedMessage
                                ?: "Error al iniciar sesión",
                            Snackbar.LENGTH_LONG
                        ).show()

                        updateUI(null)
                    }
                }
        }

        // BOTÓN REGISTRAR
        binding.btnRegistrar2.setOnClickListener {

            val email = binding.txtUser.text.toString().trim()
            val password = binding.txtPass.text.toString()

            // CREAR USUARIO EN FIREBASE
            lifecycleScope.launch {
                val call= SignInWithEmailAndPassword(auth)
                call(email,password)

                ?.onSuccess {user->
                    var email = ""

                    if(user ==null)
                        email="example@example.com"

                    Snackbar.make(
                        binding.txtUser,
                        email,
                        Snackbar.LENGTH_LONG
                    )
                }
                ?.onFailure {ex->
                    Snackbar.make(
                        binding.txtUser,
                        ex.message.toString(),
                        Snackbar.LENGTH_LONG
                    )
                }

            }
        }
    }

    // ACTUALIZAR CAMPOS
    private fun updateUI() {
        binding.txtUser.text?.clear()
        binding.txtPass.text?.clear()
    }

    // ACTUALIZAR USUARIO FIREBASE
    private fun updateUI(user: FirebaseUser?) {

        if (user != null) {
            Log.d(
                "TAG",
                "Usuario autenticado: ${user.email}"
            )
        } else {
            Log.d(
                "TAG",
                "No hay usuario autenticado"
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}
