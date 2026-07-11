package com.luxe.dialer.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(val route: String, val label: String, val icon: ImageVector) {
    Dialer("dialer", "Dialer", Icons.Filled.Dialpad),
    Recents("recents", "Recents", Icons.Filled.History),
    Contacts("contacts", "Contacts", Icons.Filled.Person),
    Settings("settings", "Settings", Icons.Filled.Settings),
}
