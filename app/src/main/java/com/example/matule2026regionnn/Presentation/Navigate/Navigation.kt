package com.example.matule2026regionnn.Presentation.Navigate

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.matule2026regionnn.Presentation.Screen.Auth.CreatePassword
import com.example.matule2026regionnn.Presentation.Screen.Auth.CreatePin
import com.example.matule2026regionnn.Presentation.Screen.Auth.CreateProfile
import com.example.matule2026regionnn.Presentation.Screen.Auth.LogInPass
import com.example.matule2026regionnn.Presentation.Screen.Auth.ResetCode
import com.example.matule2026regionnn.Presentation.Screen.Auth.ResetPassword
import com.example.matule2026regionnn.Presentation.Screen.Main.Cart
import com.example.matule2026regionnn.Presentation.Screen.Main.MainScreen
import com.example.matule2026regionnn.Presentation.Screen.Profile.Profile
import com.example.matule2026regionnn.Presentation.Screen.Project.CreateOrders
import com.example.matule2026regionnn.Presentation.Screen.Project.Orders
import com.example.matule2026regionnn.Presentation.Screen.Project.ViewOrders
import com.example.matule2026regionnn.Presentation.Screen.Splash.SplashScreen
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun Navigation(isOnline: Boolean){

    val navController = rememberNavController()
    val AuthVM: AuthViewModel = koinViewModel()
    val MainVM: MainViewModel = koinViewModel()

    NavHost(navController = navController, startDestination = NavigationRoutes.SPLASH){

        composable(NavigationRoutes.SPLASH) {
            SplashScreen(navController)
        }
        composable(NavigationRoutes.SINGPASS) {
            LogInPass(navController, AuthVM)
        }
        composable(NavigationRoutes.CREATEPROFILE) {
            CreateProfile(navController, AuthVM)
        }
        composable(NavigationRoutes.CREATEPASS) {
            CreatePassword(navController, AuthVM)
        }
        composable(NavigationRoutes.RESETPASS) {
            ResetPassword(navController, AuthVM)
        }
        composable(NavigationRoutes.OTPCODE) {
            ResetCode(navController, AuthVM)
        }
        composable(NavigationRoutes.MAINSCREEN) {
            MainScreen(navController, MainVM)
        }
        composable(NavigationRoutes.CART) {
            Cart(navController, MainVM)
        }
        composable(NavigationRoutes.ORDER) {
            Orders(navController, MainVM)
        }
        composable(NavigationRoutes.CREATEORDER) {
            CreateOrders(navController, MainVM)
        }
        composable(NavigationRoutes.PROFILE) {
            Profile(navController, MainVM)
        }
        composable(NavigationRoutes.ViewOrders) {
            ViewOrders(navController, MainVM)
        }
        composable( NavigationRoutes.CREATEPIN) {
            CreatePin(navController)
        }
    }

}