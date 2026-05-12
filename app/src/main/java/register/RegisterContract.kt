package com.example.classmate_reminders.register

interface RegisterContract {

    interface View {
        fun showError(message: String)
        fun navigateToLogin(name: String, email: String)
        fun showSuccess(message: String)
    }

    interface Presenter {
        fun onRegisterClicked(name: String, email: String, password: String, confirmPassword: String)
        fun onLoginLinkClicked()
    }
}