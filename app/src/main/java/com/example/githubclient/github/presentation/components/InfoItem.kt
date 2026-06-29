package com.example.githubclient.github.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InfoItem(
    icon: String,
    value: String
) {
    Row {
        Text(icon)
        Spacer(Modifier.width(4.dp))
        Text(value)
    }
}