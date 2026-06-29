package com.example.githubclient.github.presentation.following

import com.example.githubclient.github.domain.models.GithubUser

data class FollowingState(
    val isLoading: Boolean = false,
    val users: List<GithubUser> = emptyList(),
    val error: String? = null
)
