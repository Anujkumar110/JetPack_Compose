package com.example.assignmentcompose

import androidx.lifecycle.ViewModel

class User : ViewModel() {

    var users = mutableListOf("Anuj", "Rahul", "Amit", "Neha")

    fun addUser(name: String) {
        users.add(name)
    }
}