package com.example.classmate_reminders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userName = (activity as? MainActivity)?.getUserName() ?: "Student"
        view.findViewById<TextView>(R.id.tvGreeting).text = "Good afternoon, $userName!"

        view.findViewById<TextView>(R.id.tvAddTask).setOnClickListener {
            val bundle = Bundle().apply {
                putString("subjectName", "CSIT284")
            }
            findNavController().navigate(R.id.action_home_to_addTask, bundle)
        }

        view.findViewById<TextView>(R.id.tvViewTask).setOnClickListener {
            findNavController().navigate(R.id.action_home_to_addTask)
        }
    }
}