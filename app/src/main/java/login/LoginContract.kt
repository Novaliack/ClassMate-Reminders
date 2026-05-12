package com.example.classmate_reminders.login

interface LoginContract {

    interface View {
        fun showError(message: String)
        fun navigateToMain(userName: String, email: String)
        fun navigateToRegister()
        fun prefillEmail(email: String)
    }

    interface Presenter {
        fun onLoginClicked(email: String, password: String, registeredName: String)
        fun onRegisterLinkClicked()
        fun checkExistingSession()
    }
}