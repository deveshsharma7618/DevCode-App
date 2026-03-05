package com.deveshsharma.devcode

import com.deveshsharma.devcode.ui.screens.*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.ContactPage
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.deveshsharma.devcode.data.ThemePreferences
import com.deveshsharma.devcode.ui.theme.DevCodeTheme
import kotlinx.coroutines.launch

// Define your bottom nav items
sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Default.Home)
    object Certificates : Screen("certificates", "Certificates", Icons.Default.Badge)
    object Projects : Screen("projects", "Projects", Icons.Default.Work)
    object Contact : Screen("contact", "Contact", Icons.Default.ContactPage)
}

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val themePreferences = ThemePreferences(this)
        
        enableEdgeToEdge()
        setContent {
            val isDarkMode by themePreferences.isDarkMode.collectAsState(initial = false)
            val scope = rememberCoroutineScope()
            
            val navController = rememberNavController()

            val items = listOf(
                Screen.Home,
                Screen.Certificates,
                Screen.Projects,
                Screen.Contact
            )

            DevCodeTheme(darkTheme = isDarkMode) {
                // Determine content color based on the custom background and theme
                val contentColor = if (isDarkMode) Color.White else Color.Black

                val gradientBrush = Brush.verticalGradient(
                    colors = if (isDarkMode) listOf(
                        colorResource(id = R.color.gradient_start),
                        colorResource(id = R.color.gradient_end)
                    ) else
                    listOf(
                        colorResource(id = R.color.gradient_start_light),
                        colorResource(id = R.color.gradient_end_light)
                    )
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(brush = gradientBrush)
                ) {
                    // Provide a LocalContentColor so that all child Composables use it by default
                    CompositionLocalProvider(LocalContentColor provides contentColor) {
                        Scaffold(
                            containerColor = Color.Transparent,
                            topBar = {
                                TopAppBar(
                                    title = { 
                                        Text(
                                            text = "DevCode",
                                            color = contentColor
                                        ) 
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = Color.Transparent,
                                        titleContentColor = contentColor,
                                        actionIconContentColor = contentColor
                                    ),
                                    actions = {
                                        IconButton(onClick = { 
                                            scope.launch {
                                                themePreferences.saveDarkMode(!isDarkMode)
                                            }
                                        }) {
                                            Icon(
                                                imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                                                contentDescription = "Toggle Dark Mode",
                                                tint = contentColor
                                            )
                                        }
                                    }
                                )
                            },
                            bottomBar = {
                                NavigationBar(
                                    containerColor = Color.Transparent,
                                ) {
                                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                                    val currentDestination = navBackStackEntry?.destination

                                    items.forEach { screen ->
                                        val isSelected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                                        NavigationBarItem(
                                            icon = { 
                                                Icon(
                                                    imageVector = screen.icon, 
                                                    contentDescription = null,
                                                ) 
                                            },
                                            label = { 
                                                Text(
                                                    text = screen.title,
                                                    color = if (isSelected) MaterialTheme.colorScheme.primary else contentColor
                                                ) 
                                            },
                                            selected = isSelected,
                                            onClick = {
                                                navController.navigate(screen.route) {
                                                    popUpTo(navController.graph.findStartDestination().id) {
                                                        saveState = true
                                                    }
                                                    launchSingleTop = true
                                                    restoreState = true
                                                }
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                                unselectedIconColor = contentColor.copy(alpha = 0.6f),
                                                indicatorColor = Color.Transparent
                                            )
                                        )
                                    }
                                }
                            }
                        ) { innerPadding ->
                            NavHost(
                                navController = navController,
                                startDestination = Screen.Certificates.route,
                                modifier = Modifier.padding(innerPadding)
                            ) {
                                composable(Screen.Home.route) { HomeScreen() }
                                composable(Screen.Certificates.route) { CertificatesScreen() }
                                composable(Screen.Projects.route) { ProjectsScreen() }
                                composable(Screen.Contact.route) { ContactScreen() }
                            }
                        }
                    }
                }
            }
        }
    }
}
