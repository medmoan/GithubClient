package com.example.githubclient.github.data.remote.dto

data class PageResult<T>(
    val items: List<T> = emptyList(),
    val hasMore: Boolean = false,
    val error: String? = null
)