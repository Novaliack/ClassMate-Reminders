package com.example.classmate_reminders.login

import com.example.classmate_reminders.utils.SessionManager

class LoginPresenter(
    private val view: LoginContract.View,
    private val sessionManager: SessionManager
) : LoginContract.Presenter {

    override fun checkExistingSession() {
        if (sessionManager.isLoggedIn()) {
            view.navigateToMain(
                sessionManager.getUserName(),
                sessionManager.getUserEmail()
            )
        }
    }

    override fun onLoginClicked(email: String, password: String, registeredName: String) {
        if (email.isBlank() || password.isBlank()) {
            view.showError("Please fill in all fields")
            return
        }

        val userName = if (registeredName.isNotEmpty()) registeredName
        else email.substringBefore("@")

        sessionManager.saveSession(userName, email)
        view.navigateToMain(userName, email)
    }

    override fun onRegisterLinkClicked() {
        view.navigateToRegister()
    }
}