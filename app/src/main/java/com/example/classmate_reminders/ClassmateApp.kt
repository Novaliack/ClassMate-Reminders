package com.example.classmate_reminders

import android.app.Application
import com.example.classmate_reminders.utils.SessionManager

class ClassmateApp : Application() {

    lateinit var sessionManager: SessionManager

    override fun onCreate() {
        super.onCreate()
        sessionManager = SessionManager(this)
    }
}