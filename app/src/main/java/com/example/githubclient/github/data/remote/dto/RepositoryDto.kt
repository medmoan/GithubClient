package com.example.githubclient.github.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RepositoryDto(

    @SerializedName("id")
    val id: Long,

    @SerializedName("name")
    val name: String,

    @SerializedName("full_name")
    val fullName: String,

    @SerializedName("description")
    val description: String?,

    @SerializedName("language")
    val language: String?,

    @SerializedName("stargazers_count")
    val stars: Int,

    @SerializedName("forks_count")
    val forks: Int,

    @SerializedName("watchers_count")
    val watchers: Int,

    @SerializedName("open_issues_count")
    val openIssues: Int,

    @SerializedName("html_url")
    val htmlUrl: String,

    @SerializedName("default_branch")
    val defaultBranch: String,

    @SerializedName("created_at")
    val createdAt: String,

    @SerializedName("updated_at")
    val updatedAt: String
)