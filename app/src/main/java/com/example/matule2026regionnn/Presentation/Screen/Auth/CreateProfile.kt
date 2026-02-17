package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.uikit.Button.BigButton
import com.example.uikit.Components.SpacerH
import com.example.uikit.Inputs.InputText
import com.example.uikit.Selects.DateSelect
import com.example.uikit.Selects.TextSelect
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography


@Composable
fun CreateProfile(navController: NavHostController, viewModel: AuthViewModel) {

    val state = viewModel.state

    val buttonState = !(state.name.isEmpty() && state.patronymic.isEmpty()  && state.surname.isEmpty()
            && state.date.isEmpty()  && state.gender.isEmpty()  && state.email.isEmpty())


    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {

        SpacerH(76)

        Text("Создание Профиля", style = Typography().Title1Heavy)
        SpacerH(44)
        Text("Без профиля вы не сможете создавать проекты.", style = Typography().CaptionRegular,
            color = Placeholder
        )
        SpacerH(8)
        Text("В профиле будут храниться результаты проектов и ваши описания.", style = Typography().CaptionRegular,
            color = Placeholder)
        SpacerH(32)

        InputText(state.name, onChangeValue = {change->
            viewModel.updateState(state.copy(name =  change)) },
            false, "Имя", false
        )
        SpacerH(23)
        InputText(state.patronymic, onChangeValue = {change->
            viewModel.updateState(state.copy(patronymic =  change)) },
            false, "Отчетсво", false)
        SpacerH(23)
        DateSelect(null, state.date,
            {change->
            viewModel.updateState(state.copy(date = change))
        },"Дата рождения")
        SpacerH(23)

        TextSelect(null, state.gender,state.listGender,
            onChangeValue = {change->
                viewModel.updateState(state.copy(gender = change))
            },
            "Пол")
        SpacerH(20)

        InputText(state.surname,onChangeValue = {change->
            viewModel.updateState(state.copy(surname =  change)) },
            false, "Фамилия", false )
        SpacerH(26)
        InputText(state.email, onChangeValue = {change->
            viewModel.updateState(state.copy(email =  change)) },
            false, "Email", false)

    }

    Box(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 33.dp),
        contentAlignment = Alignment.BottomCenter) {
        BigButton("Далее", {
            navController.navigate(NavigationRoutes.CREATEPASS)
        },buttonState)
    }
}