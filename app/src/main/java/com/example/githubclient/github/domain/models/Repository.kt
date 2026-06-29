package com.example.githubclient.github.domain.models

data class Repository(

    val id: Long,
    val name: String,
    val fullName: String,
    val description: String?,
    val language: String?,
    val stars: Int,
    val forks: Int,
    val watchers: Int,
    val openIssues: Int,
    val htmlUrl: String,
    val defaultBranch: String
)