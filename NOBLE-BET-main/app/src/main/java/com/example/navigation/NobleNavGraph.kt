package com.example.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.repository.PredictionRepository
import com.example.ui.components.DrawerDestination
import com.example.ui.components.NobleDrawerContent
import com.example.ui.components.NobleTopAppBar
import com.example.ui.screens.history.VipHistoryScreen
import com.example.ui.screens.home.HomeScreen
import com.example.ui.screens.legal.AboutScreen
import com.example.ui.screens.legal.ContactScreen
import com.example.ui.screens.legal.PrivacyPolicyScreen
import com.example.ui.screens.legal.TermsConditionsScreen
import com.example.ui.screens.tips.CategoryTipsScreen
import com.example.ui.theme.NobleWhite
import com.example.viewmodel.TipsViewModel
import com.example.viewmodel.VipHistoryViewModel
import kotlinx.coroutines.launch

object NobleDestinations {
    const val HOME = "home"
    const val VIP_HISTORY = "vip_history"
    const val CATEGORY_TIPS_ROUTE = "category_tips/{categoryId}"
    const val PRIVACY_POLICY = "privacy_policy"
    const val TERMS_CONDITIONS = "terms_conditions"
    const val ABOUT = "about"
    const val CONTACT = "contact"

    fun categoryTips(categoryId: String) = "category_tips/$categoryId"
}

@Composable
fun NobleNavApp(
    repository: PredictionRepository,
    navController: NavHostController = rememberNavController()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Shared / cached ViewModels for screen instances
    val tipsViewModel = remember { TipsViewModel(repository) }
    val vipHistoryViewModel = remember { VipHistoryViewModel(repository) }

    val isHomeScreen = currentRoute == NobleDestinations.HOME

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = isHomeScreen,
        drawerContent = {
            NobleDrawerContent(
                currentRoute = currentRoute,
                onDestinationClick = { drawerItem ->
                    scope.launch {
                        drawerState.close()
                    }
                    when (drawerItem) {
                        DrawerDestination.Home -> {
                            if (currentRoute != NobleDestinations.HOME) {
                                navController.navigate(NobleDestinations.HOME) {
                                    popUpTo(NobleDestinations.HOME) { inclusive = false }
                                    launchSingleTop = true
                                }
                            }
                        }
                        DrawerDestination.PrivacyPolicy -> {
                            navController.navigate(NobleDestinations.PRIVACY_POLICY)
                        }
                        DrawerDestination.TermsConditions -> {
                            navController.navigate(NobleDestinations.TERMS_CONDITIONS)
                        }
                        DrawerDestination.About -> {
                            navController.navigate(NobleDestinations.ABOUT)
                        }
                        DrawerDestination.Contact -> {
                            navController.navigate(NobleDestinations.CONTACT)
                        }
                    }
                }
            )
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = NobleWhite,
            topBar = {
                if (isHomeScreen) {
                    NobleTopAppBar(
                        title = "NOBLE BET",
                        canNavigateBack = false,
                        onOpenDrawer = {
                            scope.launch {
                                drawerState.open()
                            }
                        }
                    )
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = NobleDestinations.HOME,
                modifier = Modifier.padding(innerPadding)
            ) {
                // Main Home Section
                composable(NobleDestinations.HOME) {
                    HomeScreen(
                        onNavigateToCategory = { categoryId ->
                            navController.navigate(NobleDestinations.categoryTips(categoryId))
                        },
                        onNavigateToVipHistory = {
                            navController.navigate(NobleDestinations.VIP_HISTORY)
                        }
                    )
                }

                // VIP History Screen (accessed directly from Home)
                composable(NobleDestinations.VIP_HISTORY) {
                    VipHistoryScreen(
                        viewModel = vipHistoryViewModel,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }

                // Individual Category Tips Screen (Daily Free Tips & 5 VIP categories)
                composable(
                    route = NobleDestinations.CATEGORY_TIPS_ROUTE,
                    arguments = listOf(
                        navArgument("categoryId") { type = NavType.StringType }
                    )
                ) { backStackEntry ->
                    val categoryId = backStackEntry.arguments?.getString("categoryId") ?: "free"
                    CategoryTipsScreen(
                        categoryId = categoryId,
                        viewModel = tipsViewModel,
                        onNavigateBack = { navController.popBackStack() }
                    )
                }

                // Drawer Screens
                composable(NobleDestinations.PRIVACY_POLICY) {
                    PrivacyPolicyScreen(
                        onNavigateBack = { navController.popBackStack() }
                    )
                }

                composable(NobleDestinations.TERMS_CONDITIONS) {
                    TermsConditionsScreen(
                        onNavigateBack = { navController.popBackStack() }
                    )
                }

                composable(NobleDestinations.ABOUT) {
                    AboutScreen(
                        onNavigateBack = { navController.popBackStack() }
                    )
                }

                composable(NobleDestinations.CONTACT) {
                    ContactScreen(
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
