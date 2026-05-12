package com.example.classmate_reminders.register

class RegisterPresenter(
    private val view: RegisterContract.View
) : RegisterContract.Presenter {

    override fun onRegisterClicked(
        name: String, email: String,
        password: String, confirmPassword: String
    ) {
        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            view.showError("Please fill in all fields")
            return
        }

        if (password != confirmPassword) {
            view.showError("Passwords do not match")
            return
        }

        view.showSuccess("Registered successfully! Please login.")
        view.navigateToLogin(name, email)
    }

    override fun onLoginLinkClicked() {
        view.navigateToLogin("", "")
    }
}