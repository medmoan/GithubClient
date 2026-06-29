package com.example.githubclient.github.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SearchUsersResponseDto(
    @SerializedName("items")
    val items: List<UserDto>
)