package com.example.githubclient.github.presentation.followers



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubclient.github.domain.GithubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FollowersViewModel(
    private val githubRepository: GithubRepository
): ViewModel() {
    private val _state = MutableStateFlow(FollowersState())
    val state = _state.asStateFlow()

    fun getFollowers(username: String) {
        _state.update {
            it.copy(isLoading = true)
        }
        viewModelScope.launch {
            githubRepository.getFollowers(username).onSuccess { result ->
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