package com.rafael.proffy.ui.finally

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.rafael.proffy.databinding.ActivityFinallyBinding
import com.rafael.proffy.ui.login.LoginActivity

class FinallyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFinallyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFinallyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ---------- Receber parâmetros ----------
        val title = intent.getStringExtra("title") ?: ""
        val subtitle = intent.getStringExtra("subtitle") ?: ""
        val buttonText = intent.getStringExtra("buttonText") ?: "Continuar"

        // ---------- Aplicar valores na UI ----------
        binding.titleText.text = title
        binding.subtitleText.text = subtitle
        binding.btnContinue.text = buttonText

        // ---------- Ação do botão ----------
        binding.btnContinue.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // impede voltar para a tela anterior
        }
    }
}
