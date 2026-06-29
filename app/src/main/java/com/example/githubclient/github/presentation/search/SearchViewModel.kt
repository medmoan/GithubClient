package com.example.githubclient.github.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubclient.github.domain.GithubRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SearchViewModel(
    private val githubRepository: GithubRepository
): ViewModel() {
    private val _state = MutableStateFlow(SearchState())
    val state = _state.asStateFlow()
    fun onQueryChange(query: String) {
        _state.update {
            it.copy(
                query = query
            )
        }
    }
    fun searchUsers(query: String, page: Int) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    query = query,
                    isLoading = true,
                    error = null
                )
            }
            try {
                githubRepository.searchUsers(query, page).collect { result ->
                    _state.update {
                        it.copy(
                            users = result.items,
                            isLoading = false,
                            error = null,
                            hasMore = result.hasMore,
                            page = page
                        )
                    }
                }
            }
            catch (e: Exception) {
                e.printStackTrace()
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message?: "Unknown Error!"
                    )
                }
            }
        }
    }

    fun loadMore() {

        if (state.value.isLoading) return
        if (!state.value.hasMore) return

        viewModelScope.launch {
            val nextPage = state.value.page + 1
            _state.update {
                it.copy(
                    isLoadingMore = true
                )
            }
            try {
                githubRepository.searchUsers(
                    query = state.value.query,
                    page = nextPage
                ).collect { result ->
                    val users = result.items
                    _state.update {
                        it.copy(
                            isLoadingMore = false,
                            users = state.value.users + users,
                            page = nextPage,
                            hasMore = result.hasMore
                        )
                    }
                }
            }
            catch (e: Exception) {
                e.printStackTrace()
                _state.update {
                    it.copy(
                        isLoadingMore = false,
                        error = e.message?: "Unknown Error!"
                    )
                }
            }




        }
    }

}