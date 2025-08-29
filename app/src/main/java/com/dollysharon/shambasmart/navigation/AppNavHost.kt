package com.dollysharon.shambasmart.navigation


import com.dollysharon.shambasmart.ui.screens.splash.SplashScreen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.dollysharon.shambasmart.data.UserDatabase
import com.dollysharon.shambasmart.repository.UserRepository
import com.dollysharon.shambasmart.ui.screens.auth.LoginScreen
import com.dollysharon.shambasmart.ui.screens.auth.RegisterScreen

import com.dollysharon.shambasmart.ui.screens.createlisting.CreatelistingScreen
import com.dollysharon.shambasmart.ui.screens.debug.DebugScreen
import com.dollysharon.shambasmart.ui.screens.home.HomeScreen
import com.dollysharon.shambasmart.ui.screens.inbox.InboxScreen
import com.dollysharon.shambasmart.ui.screens.notification.NotificationsScreen
import com.dollysharon.shambasmart.ui.screens.orderrequest.OrderRequestsScreen
import com.dollysharon.shambasmart.ui.screens.orders.OrdersScreen
import com.dollysharon.shambasmart.ui.screens.prices.PriceScreen
import com.dollysharon.shambasmart.ui.screens.profile.ProfileScreen
import com.dollysharon.shambasmart.ui.screens.saved.SavedScreen
import com.dollysharon.shambasmart.ui.screens.settings.SettingsScreen
import com.dollysharon.shambasmart.ui.screens.setup.SetupScreen

import com.dollysharon.shambasmart.ui.screens.tip.TipScreen
import com.dollysharon.shambasmart.ui.screens.weather.WeatherScreen
import com.dollysharon.shambasmart.viewmodel.AuthViewModel


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH,
) {

    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        // -------- Core screens --------
        composable(ROUT_HOME) {
            HomeScreen(navController) }


        composable(ROUT_SPLASH) {
            SplashScreen(navController) }

        composable(ROUT_SETUP)  {
            SetupScreen(navController) }

        // -------- Feature screens --------
        composable(ROUT_TIPS)  {
            TipScreen(navController)
        }
        composable(ROUT_PRICES) {
            PriceScreen(navController)
        }

        composable(ROUT_PROFILE) {
            ProfileScreen(navController)
        }

        composable(ROUT_CREATE_LISTING) {
            CreatelistingScreen(navController)
        }

        composable(ROUT_orderrequest) {
            OrderRequestsScreen(navController)
        }

        composable(ROUT_ORDERS) {
            OrdersScreen(navController)
        }

        composable(ROUT_SETTINGS) {
            SettingsScreen(navController)
        }

        composable(ROUT_SAVED) {
            SavedScreen(navController)
        }

        composable(ROUT_INBOX) {
            InboxScreen(navController)
        }

        composable(ROUT_DEBUG) {
            DebugScreen()
        }




        composable(ROUT_NOTIFICATIONS) {
            NotificationsScreen(navController)
        }

        composable(ROUT_MARKETPLACE) {
            com.dollysharon.shambasmart.ui.screens.marketplace.MarketplaceScreenShamba(navController)
        }


        composable(ROUT_WEATHER) { WeatherScreen(navController) }


        // -------- Authentication --------
        // Initialize Room DB + Repository + ViewModel (same style as your swaggy sample)
        val appDatabase = UserDatabase.getDatabase(context)
        val authRepository = UserRepository(appDatabase.userDao())
        val authViewModel: AuthViewModel = AuthViewModel(authRepository)

        composable(ROUT_REGISTER) {
            RegisterScreen(authViewModel, navController) {
                navController.navigate(ROUT_LOGIN) {
                    popUpTo(ROUT_REGISTER) { inclusive = true }
                }
            }
        }
        composable(ROUT_LOGIN) {
            LoginScreen(authViewModel, navController) {
                navController.navigate(ROUT_HOME) {
                    popUpTo(ROUT_LOGIN) { inclusive = true }
                }
            }
        }

        // -------- Listings CRUD (optional) --------
        composable(ROUT_ADD_LISTING)  {
            // AddListingScreen(navController, productViewModel)
        }
        composable(ROUT_LISTING_LIST) {
            // ListingListScreen(navController, productViewModel)
        }
        composable(
            route = ROUT_EDIT_LISTING,
            arguments = listOf(navArgument("listingId") { type = NavType.StringType })
        ) { backStackEntry ->
            val listingId = backStackEntry.arguments?.getString("listingId")
            if (listingId != null) {
                // EditListingScreen(listingId, navController, productViewModel)
            }
        }
    }
}
