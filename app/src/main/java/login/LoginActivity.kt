package com.example.classmate_reminders.login

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.classmate_reminders.ClassmateApp
import com.example.classmate_reminders.MainActivity
import com.example.classmate_reminders.R
import com.example.classmate_reminders.register.RegisterActivity
import com.example.classmate_reminders.utils.showToast
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity(), LoginContract.View {

    private lateinit var presenter: LoginContract.Presenter
    private var registeredName = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sessionManager = (application as ClassmateApp).sessionManager
        presenter = LoginPresenter(this, sessionManager)
        presenter.checkExistingSession()

        setContentView(R.layout.activity_login)

        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        val tvRegisterLink = findViewById<TextView>(R.id.tvRegisterLink)

        registeredName = intent.getStringExtra("REGISTERED_NAME") ?: ""
        val registeredEmail = intent.getStringExtra("REGISTERED_EMAIL") ?: ""
        if (registeredEmail.isNotEmpty()) {
            prefillEmail(registeredEmail)
            etEmail.setText(registeredEmail)
        }

        btnLogin.setOnClickListener {
            presenter.onLoginClicked(
                etEmail.text.toString().trim(),
                etPassword.text.toString().trim(),
                registeredName
            )
        }

        tvRegisterLink.setOnClickListener {
            presenter.onRegisterLinkClicked()
        }
    }

    override fun showError(message: String) {
        showToast(message)
    }

    override fun navigateToMain(userName: String, email: String) {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("USER_NAME", userName)
        intent.putExtra("USER_EMAIL", email)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    override fun navigateToRegister() {
        startActivity(Intent(this, RegisterActivity::class.java))
    }

    override fun prefillEmail(email: String) {
        findViewById<TextInputEditText>(R.id.etEmail)?.setText(email)
    }
}