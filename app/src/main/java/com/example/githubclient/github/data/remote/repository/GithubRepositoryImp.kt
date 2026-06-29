package com.example.githubclient.github.data.remote.repository

import com.example.githubclient.github.data.remote.api.GithubApi
import com.example.githubclient.github.data.remote.dto.PageResult
import com.example.githubclient.github.data.remote.mapper.toGithubUser
import com.example.githubclient.github.data.remote.mapper.toRepository
import com.example.githubclient.github.data.remote.mapper.toUserDetails
import com.example.githubclient.github.domain.GithubRepository
import com.example.githubclient.github.domain.models.GithubUser
import com.example.githubclient.github.domain.models.Repository
import com.example.githubclient.github.domain.models.UserDetails
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class GithubRepositoryImp(
    private val api: GithubApi
): GithubRepository {
    companion object {
        private const val PAGE_SIZE = 20
    }
    override suspend fun searchUsers(
        query: String,
        page: Int
    ): Flow<PageResult<GithubUser>> = flow {
        try {
            val returnedUsers = api
                .searchUsers(query, page)
                .items
                .map {
                    it.toGithubUser()
                }
            emit(PageResult(items = returnedUsers, hasMore = returnedUsers.size > PAGE_SIZE))
        } catch (e: Exception) {
            e.printStackTrace()
            emit(PageResult(error = e.message))
        }

    }
    override suspend fun getUser(
        username: String
    ): Result<UserDetails> {

        return try {
            val user = api
                .getUser(username)
                .toUserDetails()
            Result.success(user)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }
    override suspend fun getRepositories(username: String): Result<List<Repository>> {
        return try {
            val repositories = api
                .getRepositories(username = username)
                .map {
                    it.toRepository()
                }
            Result.success(repositories)
        }  catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }

    }

    override suspend fun getFollowing(username: String): Result<List<GithubUser>> {
        return try {
            val following = api.getFollowing(username).map { it.toGithubUser() }
            Result.success(following)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }

    override suspend fun getFollowers(username: String): Result<List<GithubUser>> {
        return try {
            val followers = api.getFollowers(username).map { it.toGithubUser() }
            Result.success(followers)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(e)
        }
    }
}