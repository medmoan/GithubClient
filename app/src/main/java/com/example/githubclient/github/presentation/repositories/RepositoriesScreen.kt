package com.example.githubclient.github.presentation.repositories

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.githubclient.github.data.remote.network.RetrofitInstance
import com.example.githubclient.github.data.remote.repository.GithubRepositoryImp
import com.example.githubclient.github.domain.models.Repository
import com.example.githubclient.github.presentation.components.RepositoryItem



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepositoriesScreen(
    repositoriesFactory: RepositoriesViewModelFactory,
    modifier: Modifier = Modifier,
    onRepositoryClick: (Repository) -> Unit = {},
    username: String,
    onNavigateBack: () -> Unit
) {
    val viewModel: RepositoriesViewModel = viewModel(factory = repositoriesFactory)
    val state by viewModel.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()


    LaunchedEffect(Unit) {
        viewModel.getRepositories(username)
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("$username repositories")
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
        LazyColumn(
            modifier = Modifier.padding(paddingValues).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            state = listState
        ) {

            itemsIndexed(state.repositories) { index, repository ->
                Column(
                    modifier = Modifier.padding(12.dp).fillMaxWidth()
                ) {
                    RepositoryItem(repository = repository, onClick = onRepositoryClick)
                }
            }
                if (state.isLoading) {
                    item {
                        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp))
                        }
                    }

            }

        }
    }
}