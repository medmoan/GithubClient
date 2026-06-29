package com.example.githubclient.github.presentation.repositories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.githubclient.github.domain.GithubRepository

class RepositoriesViewModelFactory(
    private val githubRepository: GithubRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RepositoriesViewModel::class.java)) {
            return RepositoriesViewModel(githubRepository) as T

        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}