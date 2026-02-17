package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.networklibrary.domain.model.User
import com.example.uikit.Components.SpacerH
import com.example.uikit.UI.Accent
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography

@Composable
fun CreatePin(navController: NavHostController){

    var pin by remember { mutableStateOf(emptyList<Int>()) }

    if (UserReposytory.pin.isEmpty()){
        if (pin.size == 4){
            UserReposytory.pin = pin.toString()
            navController.navigate(NavigationRoutes.MAINSCREEN)
        }
    }
    else {
        if (pin.size == 4){
            if (UserReposytory.pin == pin.toString()){
                navController.navigate(NavigationRoutes.MAINSCREEN)
            }
            else{
                pin = emptyList<Int>()
            }
        }
    }

    Column(Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
        ) {

        SpacerH(84)

        if (UserReposytory.pin.isEmpty()) {
            Text(
                "Пропустить", style = Typography().TextRegular, color = Accent,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).clickable {
                    navController.navigate(NavigationRoutes.MAINSCREEN)
                }, textAlign = TextAlign.End
            )
        }
        SpacerH(40)


        Text(if (UserReposytory.pin.isEmpty()) {"Создайте пароль"} else {"Введите пароль"},
            style = Typography().Title1Heavy, textAlign = TextAlign.Center)
        SpacerH(16)

        Text("Для защиты ваших персональных данных", style = Typography().TextRegular, color = Placeholder, textAlign = TextAlign.Center)

        SpacerH(56)

        keyBoard { pin = it }

    }
}