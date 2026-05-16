package com.virasatnamma.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.QrCode2
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.virasatnamma.data.local.VirasatDatabase
import com.virasatnamma.data.repository.HeritageRepository
import com.virasatnamma.ui.screens.HomeScreen
import com.virasatnamma.ui.screens.PassportScreen
import com.virasatnamma.ui.screens.ScannerScreen
import com.virasatnamma.ui.screens.SiteDetailsScreen
import com.virasatnamma.ui.theme.VirasatColors
import com.virasatnamma.viewmodel.HomeViewModel
import com.virasatnamma.viewmodel.PassportViewModel
import com.virasatnamma.viewmodel.ScannerViewModel
import com.virasatnamma.viewmodel.SiteDetailsViewModel

/**
 * Navigation Routes
 */
sealed class NavRoute(val route: String) {
    object Home : NavRoute("home")
    object Scanner : NavRoute("scanner")
    object Passport : NavRoute("passport")
    object SiteDetails : NavRoute("site_details/{siteId}") {
        fun createRoute(siteId: String) = "site_details/$siteId"
    }
}

/**
 * Main Navigation Graph with Bottom Navigation
 */
@Composable
fun AppNavigation(
    database: VirasatDatabase,
    navController: NavHostController = rememberNavController()
) {
    val repository = HeritageRepository(
        database.siteDao(),
        database.checkInDao()
    )
    
    // ViewModels
    val homeViewModel = remember { HomeViewModel(repository) }
    val scannerViewModel = remember { ScannerViewModel(repository) }
    val passportViewModel = remember { PassportViewModel(repository) }
    val siteDetailsViewModel = remember { SiteDetailsViewModel(repository) }
    
    var selectedRoute by remember { mutableStateOf(NavRoute.Home.route) }
    
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    Scaffold(
        bottomBar = {
            // Only show bottom bar on main screens
            if (currentRoute in listOf(NavRoute.Home.route, NavRoute.Scanner.route, NavRoute.Passport.route)) {
                NavigationBar(
                    containerColor = VirasatColors.White,
                    contentColor = VirasatColors.DarkBrown
                ) {
                    val navItems = listOf(
                        NavItem("Home", Icons.Filled.Home, NavRoute.Home.route),
                        NavItem("Scanner", Icons.Filled.QrCode2, NavRoute.Scanner.route),
                        NavItem("Passport", Icons.Filled.Favorite, NavRoute.Passport.route)
                    )
                    
                    navItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                                selectedRoute = item.route
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = VirasatColors.Saffron,
                                selectedTextColor = VirasatColors.Saffron,
                                unselectedIconColor = VirasatColors.MediumGray,
                                unselectedTextColor = VirasatColors.MediumGray,
                                indicatorColor = VirasatColors.Cream
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(color = VirasatColors.VeryLightGray)
        ) {
            NavHost(
                navController = navController,
                startDestination = NavRoute.Home.route,
                modifier = Modifier.fillMaxSize()
            ) {
                // Home Screen
                composable(NavRoute.Home.route) {
                    HomeScreen(
                        viewModel = homeViewModel,
                        onSiteClick = { siteId ->
                            navController.navigate(NavRoute.SiteDetails.createRoute(siteId))
                        },
                        onScannerClick = {
                            navController.navigate(NavRoute.Scanner.route)
                        },
                        onPassportClick = {
                            navController.navigate(NavRoute.Passport.route)
                        }
                    )
                }
                
                // Scanner Screen
                composable(NavRoute.Scanner.route) {
                    ScannerScreen(
                        viewModel = scannerViewModel,
                        onSiteFound = { siteId ->
                            navController.navigate(NavRoute.SiteDetails.createRoute(siteId))
                        },
                        onScanReset = {
                            // Reset handled in ViewModel
                        }
                    )
                }
                
                // Passport Screen
                composable(NavRoute.Passport.route) {
                    PassportScreen(
                        viewModel = passportViewModel,
                        onSiteClick = { siteId, siteName ->
                            navController.navigate(NavRoute.SiteDetails.createRoute(siteId))
                        }
                    )
                }
                
                // Site Details Screen
                composable(NavRoute.SiteDetails.route) { backStackEntry ->
                    val siteId = backStackEntry.arguments?.getString("siteId") ?: return@composable
                    
                    SiteDetailsScreen(
                        siteId = siteId,
                        viewModel = siteDetailsViewModel,
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}

/**
 * Navigation Item Data Class
 */
data class NavItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)
