package com.example.githubclient.github.domain.models

data class GithubUser(
    val id: Long,
    val username: String,
    val avatarUrl: String,
    val name: String?,
    val profileUrl: String,
    val bio: String?
)