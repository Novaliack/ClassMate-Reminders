package com.example.classmate_reminders.home

import com.example.classmate_reminders.utils.getGreeting

class HomePresenter(
    private val view: HomeContract.View
) : HomeContract.Presenter {

    override fun onViewCreated(userName: String) {
        val greeting = "${getGreeting()}, $userName!"
        view.showGreeting(greeting)
    }

    override fun onAddTaskClicked(subjectName: String) {
        view.navigateToAddTask(subjectName)
    }
}