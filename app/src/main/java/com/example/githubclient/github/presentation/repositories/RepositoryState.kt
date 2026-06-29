package com.example.githubclient.github.presentation.repositories

import com.example.githubclient.github.domain.models.Repository

data class RepositoryState(
    val isLoading: Boolean = false,
    val repositories: List<Repository> = emptyList(),
    val error: String? = null
)


