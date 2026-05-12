package com.example.classmate_reminders

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.classmate_reminders.utils.SessionManager
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private var userName: String = "Student"
    private var userEmail: String = ""
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sessionManager = (application as ClassmateApp).sessionManager

        // RETRIEVE from SharedPreferences
        userName = sessionManager.getUserName()
        userEmail = sessionManager.getUserEmail()

        if (userName == "Student") {
            userName = intent.getStringExtra("USER_NAME") ?: "Student"
            userEmail = intent.getStringExtra("USER_EMAIL") ?: ""
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Classmate Reminders"
        supportActionBar?.subtitle = "Semester 2, 2026"

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)

        val appBarConfig = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.subjectsFragment,
                R.id.tasksFragment,
                R.id.timetableFragment,
                R.id.profileFragment
            )
        )

        setupActionBarWithNavController(navController, appBarConfig)
        bottomNav.setupWithNavController(navController)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        return navHostFragment.navController.navigateUp() || super.onSupportNavigateUp()
    }

    fun getUserName() = userName
    fun getUserEmail() = userEmail
    fun getSessionManager() = sessionManager
}