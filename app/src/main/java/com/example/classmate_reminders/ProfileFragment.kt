package com.example.classmate_reminders

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_profile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sessionManager = (activity as? MainActivity)?.getSessionManager()

        val userName = sessionManager?.getUserName() ?: "Student"
        val userEmail = sessionManager?.getUserEmail() ?: ""

        view.findViewById<TextView>(R.id.tvProfileName).text = userName
        view.findViewById<TextView>(R.id.tvProfileEmail).text = userEmail

        view.findViewById<MaterialButton>(R.id.btnLogout).setOnClickListener {
            sessionManager?.clearSession()
            Toast.makeText(requireContext(), "Session cleared. Goodbye!", Toast.LENGTH_SHORT).show()

            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}