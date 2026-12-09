package com.example.firstapp.presentation.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.firstapp.databinding.ActivityLoginBinding

class Login : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // ESTADOS DE LA ACTIVITY
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initListeners()

    }

    // TODO: Implementar el metodo desde el Model
    fun initListeners() {
        binding.btnLogin.setOnClickListener {

        }
    }


    private fun updateUI() {
        binding.etEmail.text?.clear()
        binding.etPassword.text?.clear()
    }
}