package com.example.githubclient.github.domain.models

data class UserDetails(
    val id: Long,
    val username: String,
    val profileUrl: String = "https://github.com/$username",
    val avatarUrl: String,
    val name: String?,
    val bio: String?,
    val company: String?,
    val location: String?,
    val website: String?,
    val createdAt: String,
    val updatedAt: String,
    val followers: Int,
    val following: Int,
    val publicRepos: Int,
    val publicGists: Int
)
