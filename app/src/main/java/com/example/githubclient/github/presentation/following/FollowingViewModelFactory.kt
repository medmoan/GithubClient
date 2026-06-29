package com.example.githubclient.github.presentation.following

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.githubclient.github.domain.GithubRepository

class FollowingViewModelFactory(
    private val githubRepository: GithubRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FollowingViewModel::class.java)) {
            return FollowingViewModel(githubRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}