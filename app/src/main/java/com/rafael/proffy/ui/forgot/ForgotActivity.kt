package com.rafael.proffy.ui.forgot

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.rafael.proffy.R
import com.rafael.proffy.databinding.ActivityForgotBinding
import com.rafael.proffy.ui.finally.FinallyActivity

class ForgotActivity : AppCompatActivity() {

    private lateinit var binding: ActivityForgotBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgotBinding.inflate(layoutInflater)

        val view = binding.root
        setContentView(view)
        enableEdgeToEdge()

        // Cor da status bar
        window.statusBarColor = ContextCompat.getColor(this, R.color.purple)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Cores do botão
        val enabledButtonColor = ContextCompat.getColor(this, R.color.green)
        val disabledButtonColor = ContextCompat.getColor(this, R.color.shape_disable)

        val editTextEmail = binding.textInputEditEmail
        val buttonSendEmail = binding.buttonSendEmail

        // Botão voltar
        binding.buttonGoBack.setOnClickListener { finish() }

        // Validação do campo email
        editTextEmail.addTextChangedListener { text ->
            val email = text?.toString()?.trim() ?: ""
            val isValidEmail = isValidEmail(email)
            setButtonState(isValidEmail, enabledButtonColor, disabledButtonColor)
        }

        // Clique no botão ENVIAR
        buttonSendEmail.setOnClickListener {
            val email = editTextEmail.text.toString().trim()

            if (!isValidEmail(email)) {
                editTextEmail.error = "Digite um e-mail válido."
                return@setOnClickListener
            }

            // Abre a tela de conclusão (FinallyActivity)
            val intent = Intent(this, FinallyActivity::class.java)
            intent.putExtra("title", "Redefinição enviada!")
            intent.putExtra("subtitle", "Verifique seu e-mail para continuar.")
            intent.putExtra("buttonText", "Voltar ao login")
            startActivity(intent)
            finish()
        }
    }

    private fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun setButtonState(enabled: Boolean, enabledColor: Int, disabledColor: Int) {
        val buttonSendEmail = binding.buttonSendEmail
        buttonSendEmail.isEnabled = enabled

        val color = if (enabled) enabledColor else disabledColor
        buttonSendEmail.backgroundTintList = ColorStateList.valueOf(color)

        val textColor = if (enabled) {
            ContextCompat.getColor(this, R.color.shape_01_white)
        } else {
            ContextCompat.getColor(this, R.color.text_complement)
        }

        buttonSendEmail.setTextColor(textColor)
    }
}
