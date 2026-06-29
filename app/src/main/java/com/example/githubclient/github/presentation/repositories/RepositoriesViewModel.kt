package com.example.githubclient.github.presentation.repositories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubclient.github.domain.GithubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RepositoriesViewModel(
    private val githubRepository: GithubRepository
): ViewModel() {
    private val _state = MutableStateFlow(RepositoryState())
    val state = _state.asStateFlow()


    fun getRepositories(username: String) {
        _state.update {
            it.copy(
                isLoading = true,
            )
        }
        viewModelScope.launch {
            githubRepository.getRepositories(username = username).onSuccess{ repositories ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        repositories = repositories
                    )
                }
            }.onFailure { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = error.message
                    )
                }
            }
        }
    }
}