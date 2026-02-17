package com.example.matule2026regionnn.Presentation.Screen.Auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.uikit.Button.BigButton
import com.example.uikit.Button.BubbleBack
import com.example.uikit.Components.SpacerH
import com.example.uikit.Inputs.InputInt
import com.example.uikit.Inputs.InputTextAndText
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography
import kotlinx.coroutines.delay

@Composable
fun ResetCode(navController: NavHostController, viewModel: AuthViewModel ){

    val state = viewModel.state

    LaunchedEffect(state.OTPCode, state.otpID) {

        if (!state.OTPCode.isEmpty() && !state.otpID.isEmpty()) {
            viewModel.OTPRes(navController)
        }
    }

    var time by remember { mutableIntStateOf(60) }
    LaunchedEffect(key1 = time) {
        if (time > 0) {
            delay(1000L)
            time--
        }
    }
    val values = remember { mutableStateListOf(*Array(6) { "" }) }
    val focuses = remember { List(6) { FocusRequester() } }

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {

        SpacerH(68)
        BubbleBack {
            navController.navigate(NavigationRoutes.RESETPASS)
        }
        SpacerH(132)

        Text("Введите код из Email", style = Typography().Title3Semibold, modifier =  Modifier.fillMaxWidth(),
           textAlign = TextAlign.Center)
        SpacerH(20)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            repeat(6) { index ->
                InputInt(
                    value = values[index],
                    onChangeValue = { values[index] = it },
                    focusRequester = focuses[index],
                    index = index,
                    focuses = focuses
                )
                if (index == 5 && !values[index].isEmpty()){
                    viewModel.updateState(state.copy(OTPCode = values.joinToString("")))
                    time = 60
                }
            }
        }
        SpacerH(20)

        Text(  if (time > 0) { "Отправить код повторно можно будет через ${time} секунд"}
            else { "Запросить код повторно"},
            style = Typography().TextRegular, color = Placeholder,
            modifier = Modifier.fillMaxWidth()
                .clickable {
                if (time == 0) {time = 60
                    viewModel.OTPReq()
                }
            }, textAlign = TextAlign.Center)


    }


}