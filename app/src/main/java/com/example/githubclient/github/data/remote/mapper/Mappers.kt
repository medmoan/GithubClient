package com.example.githubclient.github.data.remote.mapper

import com.example.githubclient.github.data.remote.dto.RepositoryDto
import com.example.githubclient.github.data.remote.dto.UserDetailsDto
import com.example.githubclient.github.data.remote.dto.UserDto
import com.example.githubclient.github.domain.models.GithubUser
import com.example.githubclient.github.domain.models.Repository
import com.example.githubclient.github.domain.models.UserDetails


fun UserDto.toGithubUser(): GithubUser {

    return GithubUser(
        id = id,
        username = username,
        avatarUrl = avatarUrl,
        name = name,
        profileUrl = profileUrl,
        bio = bio
    )
}
fun UserDetailsDto.toUserDetails(): UserDetails {
    return UserDetails(
        id = id,
        username = login,
        avatarUrl = avatarUrl,
        name = name,
        bio = bio,
        company = company,
        location = location,
        website = blog,
        followers = followers,
        following = following,
        publicRepos = publicRepos,
        publicGists = publicGists,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun RepositoryDto.toRepository(): Repository {
    return Repository(
        id = id,
        name = name,
        fullName = fullName,
        description = description,
        language = language,
        stars = stars,
        forks = forks,
        watchers = watchers,
        openIssues = openIssues,
        htmlUrl = htmlUrl,
        defaultBranch = defaultBranch
    )
}