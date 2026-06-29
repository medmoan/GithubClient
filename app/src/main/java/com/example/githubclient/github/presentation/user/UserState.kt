package com.example.githubclient.github.presentation.user

import com.example.githubclient.github.domain.models.UserDetails

data class UserState(
    val user: UserDetails? = null,

    val isLoading: Boolean = false,

    val error: String? = null
)