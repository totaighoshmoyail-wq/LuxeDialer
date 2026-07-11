package com.luxe.dialer.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.luxe.dialer.core.permissions.PermissionGate
import com.luxe.dialer.ui.calllog.CallLogScreen
import com.luxe.dialer.ui.contacts.ContactsScreen
import com.luxe.dialer.ui.dialer.DialerScreen
import com.luxe.dialer.ui.navigation.Destination
import com.luxe.dialer.ui.settings.SettingsScreen

@Composable
fun LuxeApp() {
    PermissionGate {
        val navController = rememberNavController()
        val backStack by navController.currentBackStackEntryAsState()
        val current = backStack?.destination

        Scaffold(
            bottomBar = {
                NavigationBar {
                    Destination.entries.forEach { dest ->
                        val selected = current?.hierarchy?.any { it.route == dest.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(dest.route) {
                                    popUpTo(Destination.Dialer.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(dest.icon, contentDescription = dest.label) },
                            label = { Text(dest.label) },
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = Destination.Dialer.route,
                modifier = Modifier.padding(padding),
            ) {
                composable(Destination.Dialer.route) { DialerScreen() }
                composable(Destination.Recents.route) { CallLogScreen() }
                composable(Destination.Contacts.route) { ContactsScreen() }
                composable(Destination.Settings.route) { SettingsScreen() }
            }
        }
    }
}
