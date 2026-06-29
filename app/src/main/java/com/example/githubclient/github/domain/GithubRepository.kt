package com.example.githubclient.github.domain

import com.example.githubclient.github.data.remote.dto.PageResult
import com.example.githubclient.github.domain.models.GithubUser
import com.example.githubclient.github.domain.models.Repository
import com.example.githubclient.github.domain.models.UserDetails
import kotlinx.coroutines.flow.Flow

interface GithubRepository {
    suspend fun searchUsers(query: String, page: Int): Flow<PageResult<GithubUser>>
    suspend fun getUser(username: String): Result<UserDetails>
    suspend fun getRepositories(username: String): Result<List<Repository>>
    suspend fun getFollowing(username: String): Result<List<GithubUser>>
    suspend fun getFollowers(username: String): Result<List<GithubUser>>
}