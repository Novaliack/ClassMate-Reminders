package com.example.classmate_reminders.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.classmate_reminders.ClassmateApp
import com.example.classmate_reminders.R
import com.example.classmate_reminders.login.LoginActivity
import com.example.classmate_reminders.utils.showToast
import com.google.android.material.button.MaterialButton

class ProfileFragment : Fragment(), ProfileContract.View {

    private lateinit var presenter: ProfileContract.Presenter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_profile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sessionManager = (requireActivity().application as ClassmateApp).sessionManager
        presenter = ProfilePresenter(this, sessionManager)
        presenter.onViewCreated()

        view.findViewById<MaterialButton>(R.id.btnLogout).setOnClickListener {
            presenter.onLogoutClicked()
        }
    }

    override fun showUserInfo(name: String, email: String) {
        view?.findViewById<TextView>(R.id.tvProfileName)?.text = name
        view?.findViewById<TextView>(R.id.tvProfileEmail)?.text = email
    }

    override fun showMessage(message: String) {
        requireContext().showToast(message)
    }

    override fun navigateToLogin() {
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }
}