package com.example.githubclient.github.presentation.followers

import com.example.githubclient.github.domain.models.GithubUser

data class FollowersState(
    val isLoading: Boolean = false,
    val users: List<GithubUser> = emptyList(),
    val error: String? = null
)
