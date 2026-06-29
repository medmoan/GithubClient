package com.example.githubclient.github.presentation.user

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.githubclient.github.data.remote.network.RetrofitInstance
import com.example.githubclient.github.data.remote.repository.GithubRepositoryImp
import com.example.githubclient.github.presentation.components.UserContent
import com.example.githubclient.github.presentation.followers.FollowersViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserScreen(
    userFactory: UserViewModelFactory,
    username: String,
    onRepositoriesClick: (String) -> Unit,
    onFollowersClick: (String) -> Unit,
    onFollowingClick: (String) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {

    val viewModel: UserViewModel = viewModel(factory = userFactory)

    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(username) {
        viewModel.getUserDetails(username)
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("$username Following")
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier.padding(paddingValues).fillMaxSize()
        ) {

            when {

                state.isLoading -> {

                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.error != null -> {

                    Text(
                        text = state.error!!,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.user != null -> {

                    UserContent(
                        getState = { state },
                        onRepositoriesClick = {
                            onRepositoriesClick(username)
                        },
                        onFollowersClick = {
                            onFollowersClick(username)
                        },
                        onFollowingClick = {
                            onFollowingClick(username)
                        }
                    )
                }
            }
        }
    }

}