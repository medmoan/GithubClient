package com.example.githubclient.github.presentation

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.core.net.toUri
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.githubclient.github.presentation.followers.FollowersScreen
import com.example.githubclient.github.presentation.followers.FollowersViewModelFactory
import com.example.githubclient.github.presentation.following.FollowingScreen
import com.example.githubclient.github.presentation.following.FollowingViewModelFactory
import com.example.githubclient.github.presentation.repositories.RepositoriesScreen
import com.example.githubclient.github.presentation.repositories.RepositoriesViewModelFactory
import com.example.githubclient.github.presentation.search.SearchScreen
import com.example.githubclient.github.presentation.search.SearchViewModelFactory
import com.example.githubclient.github.presentation.user.UserScreen
import com.example.githubclient.github.presentation.user.UserViewModelFactory
import kotlinx.serialization.Serializable

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    searchFactory: SearchViewModelFactory,
    userFactory: UserViewModelFactory,
    repositoriesFactory: RepositoriesViewModelFactory,
    followingFactory: FollowingViewModelFactory,
    followersFactory: FollowersViewModelFactory
) {
    val context = LocalContext.current

    fun openBrowser(url: String) {
        context.startActivity(
            Intent(
                Intent.ACTION_VIEW,
                url.toUri()
            )
        )
    }
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Searchable) {
        composable<Searchable> {
            SearchScreen(
                searchFactory = searchFactory,
                modifier = modifier,
                onUserClick = { user ->
                    navController.navigate(
                        UserProfile(username = user.username)
                    )
                }
            )
        }
        composable<UserProfile> {  backStackEntry ->
            val username = backStackEntry.arguments!!.getString("username")!!
            UserScreen(
                userFactory = userFactory,
                modifier = modifier,
                username = username,
                onRepositoriesClick = { username ->
                    navController.navigate(
                        Repositories(username = username)
                    )
                },
                onFollowersClick = { username ->
                    navController.navigate(Followers(username))
                },
                onFollowingClick = { username ->
                    navController.navigate(Following(username))
                },
                onNavigateBack = {
                    navController.navigateUp()
                }

            )
        }
        composable<Repositories> { backStackEntry ->
            val username = backStackEntry.arguments!!.getString("username")!!
            RepositoriesScreen(
                repositoriesFactory = repositoriesFactory,
                modifier = modifier,
                username = username,
                onNavigateBack = {
                    navController.navigateUp()
                },
                onRepositoryClick = { repository ->
                    openBrowser(repository.htmlUrl)
                }
            )
        }
        composable<Following> { backStackEntry ->
            val username = backStackEntry.arguments!!.getString("username")!!
            FollowingScreen(
                followingFactory = followingFactory,
                modifier = modifier,
                username = username,
                onNavigateBack = {
                    navController.navigateUp()
                },
                onUserClick = { user ->
                    openBrowser(user.profileUrl)
                }
            )
        }
        composable<Followers> { backStackEntry ->
            val username = backStackEntry.arguments!!.getString("username")!!
            FollowersScreen(
                followersFactory = followersFactory,
                modifier = modifier,
                username = username,
                onNavigateBack = {
                    navController.navigateUp()
                },
                onUserClick = { user ->
                    openBrowser(user.profileUrl)
                }
            )
        }
    }
}

@Serializable
data class Repositories(val username: String)
@Serializable
object Searchable

@Serializable
data class UserProfile(val username: String)
@Serializable
data class Following(val username: String)
@Serializable
data class Followers(val username: String)