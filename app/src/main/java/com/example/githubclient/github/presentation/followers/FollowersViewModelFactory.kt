package com.example.githubclient.github.presentation.followers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.githubclient.github.domain.GithubRepository

class FollowersViewModelFactory(
    private val githubRepository: GithubRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FollowersViewModel::class.java)) {
            return FollowersViewModel(githubRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}