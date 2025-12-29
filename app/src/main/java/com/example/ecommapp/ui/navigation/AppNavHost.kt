package com.example.ecommapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ecommapp.ui.screens.OrderConfirmationScreen
import com.example.ecommapp.ui.screens.SearchScreen
import com.example.ecommapp.ui.screens.WishListScreen
import com.example.ecommapp.ui.screens.auth.AuthViewModel
import com.example.ecommapp.ui.screens.auth.LoginScreen
import com.example.ecommapp.ui.screens.auth.RegisterScreen
import com.example.ecommapp.ui.screens.auth.SplashScreen
import com.example.ecommapp.ui.screens.cart.CartScreen
import com.example.ecommapp.ui.screens.categories.CategoryScreen
import com.example.ecommapp.ui.screens.home.HomeScreen
import com.example.ecommapp.ui.screens.product.ProductDetailScreen
import com.example.ecommapp.ui.screens.profile.ProfileScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel = hiltViewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(
                navController = navController,
                viewModel = authViewModel
            )
        }

        composable(Routes.REGISTER) {
            RegisterScreen(
                navController = navController,
                viewModel = authViewModel
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                navController = navController
            )
        }

        composable(
            route = Routes.CATEGORY + "/{categoryId}/{categoryName}",
            arguments = listOf(
                navArgument("categoryId") { type = NavType.IntType },
                navArgument("categoryName") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val categoryId = backStackEntry.arguments?.getInt("categoryId")!!
            val categoryName = backStackEntry.arguments?.getString("categoryName")!!

            CategoryScreen(
                navController = navController,
                categoryId = categoryId,
                categoryName = categoryName
            )
        }

        composable(
            route = Routes.PRODUCT_DETAIL + "/{productId}",
            arguments = listOf(
                navArgument("productId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val productId = backStackEntry.arguments?.getInt("productId")!!

            ProductDetailScreen(
                navController = navController,
                productId = productId
            )
        }

        composable(Routes.CART) {
            CartScreen(
                navController = navController,
                viewModel = hiltViewModel()
            )
        }

        composable(Routes.SEARCH_SCREEN) {
            SearchScreen(
                navController = navController
            )
        }

        composable(Routes.WISHLIST) {
            WishListScreen(
                navController = navController
            )
        }

        composable(Routes.PROFILE) { backStackEntry ->
            ProfileScreen(
                navController = navController,
                viewModel = hiltViewModel(backStackEntry)
            )
        }

        composable(
            route = Routes.ORDER_CONFIRMATION + "/{orderId}/{total}",
            arguments = listOf(
                navArgument("orderId") { type = NavType.LongType },
                navArgument("total") { type = NavType.FloatType }
            )
        ) { backStackEntry ->

            val orderId = backStackEntry.arguments!!.getLong("orderId")
            val total = backStackEntry.arguments!!.getFloat("total")

            OrderConfirmationScreen(
                navController = navController,
                orderId = orderId,
                totalAmount = total.toDouble()
            )
        }
    }
}
