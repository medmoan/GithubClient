package com.example.githubclient.github.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.githubclient.github.domain.GithubRepository

class SearchViewModelFactory(
    private val githubRepository: GithubRepository
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            return SearchViewModel(githubRepository) as T
        }
        throw IllegalArgumentException("Cannot find this ViewModel class!")
    }
}