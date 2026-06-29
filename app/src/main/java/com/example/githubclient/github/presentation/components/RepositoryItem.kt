package com.example.githubclient.github.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.githubclient.github.domain.models.Repository
@Composable
fun RepositoryItem(
    repository: Repository,
    onClick: (Repository) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        onClick = { onClick(repository) },
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = repository.name,
                style = MaterialTheme.typography.titleLarge
            )

            repository.description?.let {
                Spacer(Modifier.height(8.dp))

                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                InfoItem("⭐", repository.stars.toString())

                InfoItem("🍴", repository.forks.toString())

                InfoItem("👀", repository.watchers.toString())
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Default Branch: ${repository.defaultBranch}",
                style = MaterialTheme.typography.bodySmall
            )

            Text(
                text = "Open Issues: ${repository.openIssues}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}