package com.example.classmate_reminders.home

interface HomeContract {

    interface View {
        fun showGreeting(greeting: String)
        fun navigateToAddTask(subjectName: String)
    }

    interface Presenter {
        fun onViewCreated(userName: String)
        fun onAddTaskClicked(subjectName: String)
    }
}