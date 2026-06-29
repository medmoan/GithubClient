package com.example.githubclient.github.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubclient.github.domain.GithubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UserViewModel(
    private val githubRepository: GithubRepository
): ViewModel() {
    val state = MutableStateFlow(UserState())

    fun getUserDetails(username: String) {
        state.update {
            it.copy(
                isLoading = true
            )
        }
        viewModelScope.launch {
            githubRepository.getUser(username)
                .onSuccess { userDetails ->
                    state.update {
                        it.copy(
                            isLoading = false,
                            user = userDetails
                        )
                    }
                }
                .onFailure { error ->
                    state.update {
                        it.copy(
                            isLoading = false,
                            error = error.message?: "Unknown Error!"
                        )
                    }
                }
        }
    }
}