package com.rafael.proffy.ui.login

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityLoginBinding
import com.rafael.proffy.ui.forgot.ForgotActivity
import com.rafael.proffy.ui.register.RegisterStepOneActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ajuste do status bar
        enableEdgeToEdge()
        window.statusBarColor = getColor(R.color.purple)

        // Ajuste para evitar sobreposição com barras do sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Botões
        setupListeners()
    }

    private fun setupListeners() {
        binding.buttonForgot.setOnClickListener {
            openForgot()
        }

        binding.buttonSignup.setOnClickListener {
            openRegister()
        }
    }

    private fun openForgot() {
        startActivity(Intent(this, ForgotActivity::class.java))
    }

    private fun openRegister() {
        startActivity(Intent(this, RegisterStepOneActivity::class.java))
    }
}
