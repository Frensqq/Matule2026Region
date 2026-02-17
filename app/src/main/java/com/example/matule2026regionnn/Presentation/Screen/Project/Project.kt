package com.example.matule2026regionnn.Presentation.Screen.Project

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.Screen.Main.TabNavigate
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.uikit.Card.PrimaryCard
import com.example.uikit.Components.SpacerH
import com.example.uikit.Components.SpacerW
import com.example.uikit.Components.TabBar
import com.example.uikit.R
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography

@Composable
fun Orders(navController: NavHostController, viewModel: MainViewModel){

    val state = viewModel.state
    LaunchedEffect(Unit) {
        viewModel.ListProject()
    }

    Column(modifier = Modifier.fillMaxSize()) {

        SpacerH(72)

        Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            SpacerW(20)

            Text("Заказы", style =  Typography().Title2Semibold, modifier =  Modifier.padding(top = 2.dp) )

            Icon(painter = painterResource(R.drawable.icon_plus), contentDescription = null,
                tint = Placeholder, modifier = Modifier.padding(top = 6.dp).clickable{
                    navController.navigate(NavigationRoutes.CREATEORDER)
                }
            )
        }
        SpacerH(40)
        LazyColumn(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
            items(state.ResponsesProject){item ->
                PrimaryCard(item.title ,true,
                    {
                        viewModel.updateState(state.copy(Project = item))
                        navController.navigate(NavigationRoutes.ViewOrders)
                    },{
                    },"", "")
                SpacerH(20)
            }
        }

    }

    TabBar(state.cutrnetTabCategory) {
        if (state.cutrnetTabCategory != it){
            viewModel.updateState(state.copy(cutrnetTabCategory = it))
            TabNavigate(viewModel, navController)
        }
    }
}
