package com.example.classmate_reminders.profile

interface ProfileContract {

    interface View {
        fun showUserInfo(name: String, email: String)
        fun navigateToLogin()
        fun showMessage(message: String)
    }

    interface Presenter {
        fun onViewCreated()
        fun onLogoutClicked()
    }
}