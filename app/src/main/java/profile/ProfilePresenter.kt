package com.example.classmate_reminders.profile

import com.example.classmate_reminders.utils.SessionManager

class ProfilePresenter(
    private val view: ProfileContract.View,
    private val sessionManager: SessionManager
) : ProfileContract.Presenter {

    override fun onViewCreated() {
        // RETRIEVE from SharedPreferences
        val name = sessionManager.getUserName()
        val email = sessionManager.getUserEmail()
        view.showUserInfo(name, email)
    }

    override fun onLogoutClicked() {
        // CLEAR SharedPreferences
        sessionManager.clearSession()
        view.showMessage("Session cleared. Goodbye!")
        view.navigateToLogin()
    }
}