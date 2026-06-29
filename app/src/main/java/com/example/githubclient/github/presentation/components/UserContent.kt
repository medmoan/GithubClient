package com.example.githubclient.github.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.githubclient.github.presentation.user.UserState

@Composable
fun UserContent(
    getState: () -> UserState,
    onRepositoriesClick: () -> Unit,
    onFollowersClick: () -> Unit,
    onFollowingClick: () -> Unit
) {
    val state = getState()
    val user = state.user!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        AsyncImage(
            model = user.avatarUrl,
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = user.name ?: "",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "@${user.username}",
            style = MaterialTheme.typography.bodyMedium
        )

        if (!user.bio.isNullOrBlank()) {

            Spacer(Modifier.height(12.dp))

            Text(
                text = user.bio
            )
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            val nothing: () -> Unit = {}

            UserInfoCard(
                title = "Repositories",
                value = state.user.publicRepos.toString(),
                onClick = onRepositoriesClick,
                width = 108.dp
            )

            UserInfoCard(
                title = "Followers",
                value = state.user.followers.toString(),
                onClick = if (state.user.followers > 0) onFollowersClick else nothing
            )

            UserInfoCard(
                title = "Following",
                value = state.user.following.toString(),
                onClick = if (state.user.following > 0) onFollowingClick else nothing
            )


        }
        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            if (!user.location.isNullOrBlank()) {
                UserInfoRow(
                    icon = "📍",
                    title = "Location",
                    value = user.location
                )
            }

            if (!user.company.isNullOrBlank()) {
                UserInfoRow(
                    icon = "🏢",
                    title = "Company",
                    value = user.company
                )
            }

            if (!user.website.isNullOrBlank()) {
                UserInfoRow(
                    icon = "🔗",
                    title = "Website",
                    value = user.website
                )
            }

            UserInfoRow(
                icon = "📅",
                title = "Joined",
                value = user.createdAt
            )
        }
    }
}