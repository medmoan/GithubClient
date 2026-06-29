package com.example.githubclient.github.presentation.search

import com.example.githubclient.github.domain.models.GithubUser

data class SearchState(
    val query: String = "",

    val users: List<GithubUser> = emptyList(),

    val isLoading: Boolean = false,
    val isLoadingMore: Boolean = false,

    val error: String? = null,

    val page: Int = 1,

    val hasMore: Boolean = true
)