package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.uikit.Button.BigButton
import com.example.uikit.Components.SpacerH
import com.example.uikit.Inputs.InputTextAndText

@Composable
fun CreatePassword(navController: NavHostController, viewModel: AuthViewModel ){

    val state = viewModel.state

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {

        SpacerH(103)
        HeaderAuth("Создание пароля", "Введите новый пароль")

        SpacerH(79)

        InputTextAndText(
            state.password,
            onChangeValue = {change->
                viewModel.updateState(state.copy(password = change))
            },
            isPass = true,
            isError = state.password.length < 8 && !state.password.isEmpty(),
            placeholder = "**********",
            errorText = "Пароль менее 8 символов",
            text = "Пароль"
        )
        SpacerH(11)
        InputTextAndText(
            state.passwordConfirm,
            onChangeValue = {change->
                viewModel.updateState(state.copy(passwordConfirm = change))
            },
            isPass = true,
            isError = state.password != state.passwordConfirm,
            placeholder = "**********",
            errorText =  "Пароли не совпадают",
            text = "Повторите пароль"
        )
        SpacerH(36)
        BigButton("Создать", {
                viewModel.RegistrationUser(navController)
        }, !state.password.isEmpty() && !state.passwordConfirm.isEmpty() && (state.password == state.passwordConfirm))
    }


}