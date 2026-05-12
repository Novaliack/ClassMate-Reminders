package com.example.classmate_reminders.register

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.classmate_reminders.R
import com.example.classmate_reminders.login.LoginActivity
import com.example.classmate_reminders.utils.showToast
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity(), RegisterContract.View {

    private lateinit var presenter: RegisterContract.Presenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        presenter = RegisterPresenter(this)

        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<TextInputEditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)
        val tvLoginLink = findViewById<TextView>(R.id.tvLoginLink)

        btnRegister.setOnClickListener {
            presenter.onRegisterClicked(
                etName.text.toString().trim(),
                etEmail.text.toString().trim(),
                etPassword.text.toString().trim(),
                etConfirmPassword.text.toString().trim()
            )
        }

        tvLoginLink.setOnClickListener {
            presenter.onLoginLinkClicked()
        }
    }

    override fun showError(message: String) = showToast(message)

    override fun showSuccess(message: String) = showToast(message)

    override fun navigateToLogin(name: String, email: String) {
        val intent = Intent(this, LoginActivity::class.java)
        if (name.isNotEmpty()) intent.putExtra("REGISTERED_NAME", name)
        if (email.isNotEmpty()) intent.putExtra("REGISTERED_EMAIL", email)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
        finish()
    }
}