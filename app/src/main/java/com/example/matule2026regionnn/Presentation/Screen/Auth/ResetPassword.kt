package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.uikit.Button.BigButton
import com.example.uikit.Components.SpacerH
import com.example.uikit.Inputs.InputTextAndText

@Composable
fun ResetPassword(navController: NavHostController, viewModel: AuthViewModel ){

    val state = viewModel.state

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {

        SpacerH(103)
        HeaderAuth("Сброс пароля", "Введите email")

        SpacerH(59)

        InputTextAndText(
            state.email,
            onChangeValue = {change->
                viewModel.updateState(state.copy(email = change))
            },
            isPass = false,
            isError = false,
            placeholder = "example@e.com",
            errorText = null,
            text = "Вход по Email"
        )
        SpacerH(69)

        BigButton("Далее", {
            viewModel.OTPReq()
            navController.navigate(NavigationRoutes.OTPCODE)
        }, !state.email.isEmpty())
    }


}