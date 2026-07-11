package com.luxe.dialer.ui.calllog

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.CallMissed
import androidx.compose.material.icons.filled.CallReceived
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.luxe.dialer.domain.model.CallType
import com.luxe.dialer.theme.LocalThemeSpec
import com.luxe.dialer.ui.components.Avatar
import java.text.DateFormat
import java.util.Date

@Composable
fun CallLogScreen(viewModel: CallLogViewModel = hiltViewModel()) {
    val entries by viewModel.entries.collectAsStateWithLifecycle()
    val spec = LocalThemeSpec.current

    LazyColumn(Modifier.fillMaxSize()) {
        items(entries, key = { it.id }) { e ->
            val (icon, tint) = when (e.type) {
                CallType.OUTGOING -> Icons.Filled.CallMade to spec.primary
                CallType.INCOMING -> Icons.Filled.CallReceived to spec.secondary
                CallType.MISSED, CallType.REJECTED -> Icons.Filled.CallMissed to spec.error
                else -> Icons.Filled.Call to spec.onSurfaceVariant
            }
            ListItem(
                headlineContent = { Text(e.label) },
                supportingContent = {
                    Row {
                        Icon(icon as ImageVector, contentDescription = null, tint = tint)
                        Text(
                            "  " + DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
                                .format(Date(e.timestampMillis)),
                            color = spec.onSurfaceVariant,
                        )
                    }
                },
                leadingContent = { Avatar(e.label, e.photoUri) },
                trailingContent = {
                    IconButton(onClick = { viewModel.callBack(e) }) {
                        Icon(Icons.Filled.Call, contentDescription = "Call back", tint = spec.primary)
                    }
                },
            )
        }
    }
}
