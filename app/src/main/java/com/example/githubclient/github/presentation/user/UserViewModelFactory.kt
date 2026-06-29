package com.example.githubclient.github.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.githubclient.github.domain.GithubRepository

class UserViewModelFactory(
    private val githubRepository: GithubRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(UserViewModel::class.java)) {
            return UserViewModel(githubRepository) as T


        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}