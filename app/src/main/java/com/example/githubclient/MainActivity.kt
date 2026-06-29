package com.example.githubclient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.githubclient.github.data.remote.network.RetrofitInstance
import com.example.githubclient.github.data.remote.repository.GithubRepositoryImp
import com.example.githubclient.github.presentation.AppNavigation
import com.example.githubclient.github.presentation.followers.FollowersViewModelFactory
import com.example.githubclient.github.presentation.following.FollowingViewModelFactory
import com.example.githubclient.github.presentation.repositories.RepositoriesViewModelFactory

import com.example.githubclient.github.presentation.search.SearchViewModelFactory
import com.example.githubclient.github.presentation.user.UserViewModelFactory
import com.example.githubclient.ui.theme.GithubClientTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val githubApi = RetrofitInstance.githubApi

        val githubRepository = GithubRepositoryImp(githubApi)

        val searchFactory = SearchViewModelFactory(githubRepository)

        val userFactory = UserViewModelFactory(githubRepository)

        val repositoriesFactory = RepositoriesViewModelFactory(githubRepository)

        val followingFactory = FollowingViewModelFactory(githubRepository)

        val followersFactory = FollowersViewModelFactory(githubRepository)

        setContent {
            GithubClientTheme {
                    AppNavigation(
                        searchFactory = searchFactory,
                        userFactory = userFactory,
                        repositoriesFactory = repositoriesFactory,
                        followersFactory = followersFactory,
                        followingFactory = followingFactory
                    )


            }
                }

    }
}
