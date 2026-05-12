package com.example.classmate_reminders.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.classmate_reminders.MainActivity
import com.example.classmate_reminders.R

class HomeFragment : Fragment(), HomeContract.View {

    private lateinit var presenter: HomeContract.Presenter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presenter = HomePresenter(this)

        val userName = (activity as? MainActivity)?.getUserName() ?: "Student"
        presenter.onViewCreated(userName)

        view.findViewById<TextView>(R.id.tvAddTask).setOnClickListener {
            presenter.onAddTaskClicked("CSIT284")
        }

        view.findViewById<TextView>(R.id.tvViewTask).setOnClickListener {
            presenter.onAddTaskClicked("CSIT284")
        }
    }

    override fun showGreeting(greeting: String) {
        view?.findViewById<TextView>(R.id.tvGreeting)?.text = greeting
    }

    override fun navigateToAddTask(subjectName: String) {
        val bundle = Bundle().apply { putString("subjectName", subjectName) }
        findNavController().navigate(R.id.action_home_to_addTask, bundle)
    }
}