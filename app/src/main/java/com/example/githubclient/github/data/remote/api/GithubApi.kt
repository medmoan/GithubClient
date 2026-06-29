package com.example.githubclient.github.data.remote.api

import com.example.githubclient.github.data.remote.dto.RepositoryDto
import com.example.githubclient.github.data.remote.dto.SearchUsersResponseDto
import com.example.githubclient.github.data.remote.dto.UserDetailsDto
import com.example.githubclient.github.data.remote.dto.UserDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// search/users?q=john&page=1
interface GithubApi {
    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") q: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int = 20
    ): SearchUsersResponseDto

    @GET("users/{username}")
    suspend fun getUser(
        @Path("username")
        username: String
    ): UserDetailsDto

    @GET("users/{username}/repos")
    suspend fun getRepositories(
        @Path("username") username: String
    ): List<RepositoryDto>

    @GET("users/{username}/followers")
    suspend fun getFollowers(
        @Path("username") username: String
    ): List<UserDto>

    @GET("users/{username}/following")
    suspend fun getFollowing(
        @Path("username") username: String
    ): List<UserDto>
    companion object {
        const val BASE_URL = "https://api.github.com/"
    }
}
