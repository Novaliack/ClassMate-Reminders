package com.example.classmate_reminders

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class AddTaskFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_add_task, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val subjectName = arguments?.getString("subjectName") ?: ""
        view.findViewById<TextInputEditText>(R.id.etSubject).setText(subjectName)

        view.findViewById<MaterialButton>(R.id.btnSaveTask).setOnClickListener {
            val title = view.findViewById<TextInputEditText>(R.id.etTaskTitle).text.toString()
            if (title.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a task title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(requireContext(), "Task saved!", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }
}