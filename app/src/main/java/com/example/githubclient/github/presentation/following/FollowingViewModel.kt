package com.example.githubclient.github.presentation.following

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubclient.github.domain.GithubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FollowingViewModel(
    private val githubRepository: GithubRepository
): ViewModel() {
    private val _state = MutableStateFlow(FollowingState())
    val state = _state.asStateFlow()

    fun getFollowing(username: String) {
        _state.update {
            it.copy(isLoading = true)
        }
        viewModelScope.launch {
            githubRepository.getFollowing(username).onSuccess { result ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        users = result
                    )
                }

            }.onFailure { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = error.message?: "Unknown Error!"
                    )
                }
            }
        }

    }
}