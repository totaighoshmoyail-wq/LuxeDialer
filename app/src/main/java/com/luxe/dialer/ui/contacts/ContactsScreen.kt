package com.luxe.dialer.ui.contacts

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.luxe.dialer.theme.LocalThemeSpec
import com.luxe.dialer.ui.components.Avatar

@Composable
fun ContactsScreen(viewModel: ContactsViewModel = hiltViewModel()) {
    val contacts by viewModel.contacts.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val spec = LocalThemeSpec.current

    Column(Modifier.fillMaxSize().padding(horizontal = 12.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = viewModel::onQueryChange,
            placeholder = { Text("Search contacts") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        )
        LazyColumn(Modifier.fillMaxSize()) {
            items(contacts, key = { it.id }) { c ->
                ListItem(
                    headlineContent = { Text(c.displayName) },
                    supportingContent = { Text(c.phoneNumber, color = spec.onSurfaceVariant) },
                    leadingContent = { Avatar(c.displayName, c.photoUri) },
                    trailingContent = {
                        androidx.compose.foundation.layout.Row {
                            IconButton(onClick = { viewModel.toggleFavorite(c) }) {
                                Icon(
                                    if (c.isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                    contentDescription = "Favorite",
                                    tint = if (c.isFavorite) spec.accent else spec.onSurfaceVariant,
                                )
                            }
                            IconButton(onClick = { viewModel.call(c) }) {
                                Icon(Icons.Filled.Call, contentDescription = "Call", tint = spec.primary)
                            }
                        }
                    },
                )
            }
        }
    }
}
