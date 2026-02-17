package com.example.matule2026regionnn.Presentation.Screen.Splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.ViewModels.SplashScreenViewModule
import com.example.uikit.UI.White

@Composable
fun SplashScreen( navController: NavHostController, viewModule: SplashScreenViewModule = viewModel()){

    viewModule.launch(navController)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
               brush = Brush.linearGradient(
                   colors = listOf(
                       Color(0xffA6E6D3).copy(alpha = 0.05f),
                       Color(0xff63D4B0).copy(alpha = 0.5f),
                       Color(0xff00C07F),
                       Color(0xff63D4B0).copy(alpha = 0.5f),
                       Color(0xffA6E6D3).copy(alpha = 0.05f),
                   )
               )
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Matule",
            fontSize = 40.sp,
            lineHeight = 64.sp,
            letterSpacing = 1.04.sp,
            fontWeight = FontWeight(400),
            color = White
        )
    }
}