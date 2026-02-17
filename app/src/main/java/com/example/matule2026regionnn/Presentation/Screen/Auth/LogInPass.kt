package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Domain.Patterns.isEmailValid
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.uikit.Components.SpacerH
import com.example.matule2026regionnn.R
import com.example.uikit.Button.BigButton
import com.example.uikit.Components.SpacerW
import com.example.uikit.Inputs.InputTextAndText
import com.example.uikit.UI.Accent
import com.example.uikit.UI.Typography

@Composable
fun LogInPass(navController: NavHostController, viewModel: AuthViewModel ){

    val state = viewModel.state

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {

        SpacerH(103)
        HeaderAuth("Добро пожаловать!", "Войдите, чтобы пользоваться функциями приложения!")
        SpacerH(63)
        InputTextAndText(
            state.email,
            onChangeValue = {
                viewModel.updateState(state.copy(email = it))
            },
            isPass = false,
            isError = !state.email.isEmailValid() && !state.email.isEmpty(),
            placeholder = "example@mail.com",
            errorText = "Email не соответствует патерну",
            text = "Вход по E-mail"
        )
        SpacerH(13)
        InputTextAndText(
            state.password,
            onChangeValue = {
                viewModel.updateState(state.copy(password = it))
            },
            isPass = true,
            isError = state.password.length < 8 && !state.password.isEmpty(),
            placeholder = "**********",
            errorText =  "Пароль менее 8 символов",
            text = "Пароль"
        )
        SpacerH(13)
        BigButton("Далее", {
            viewModel.AuthUser(navController)
        }, !state.email.isEmpty() && !state.password.isEmpty()
                && !(state.password.length < 8) && state.email.isEmailValid())

        SpacerH(18)

        TextButtonLoginIn("Нет аккаунта? Зарегистрируйтесь!", {
            navController.navigate(NavigationRoutes.CREATEPROFILE)
        })
        SpacerH(17)
        TextButtonLoginIn("Забыл пароль?", {
            navController.navigate(NavigationRoutes.RESETPASS)
        })
    }
}
@Composable
fun TextButtonLoginIn(text: String, onClick: () -> Unit){

    Text(text = text, style = Typography().TextMedium, color = Accent, textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth().clickable{onClick()})

}
