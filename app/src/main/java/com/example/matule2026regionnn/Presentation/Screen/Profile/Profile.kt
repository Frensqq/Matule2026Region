package com.example.matule2026regionnn.Presentation.Screen.Profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Presentation.Screen.Main.TabNavigate
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.matule2026regionnn.R
import com.example.uikit.Components.SpacerH
import com.example.uikit.Components.SpacerW
import com.example.uikit.Components.TabBar
import com.example.uikit.Controls.Toggle
import com.example.uikit.UI.Black
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography

@Composable
fun Profile(navController: NavHostController, viewModel: MainViewModel){

    val state = viewModel.state
    var stateToggle by remember { mutableStateOf(UserReposytory.Notification) }

    Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)){

        SpacerH(76)

        Text(UserReposytory.Name, style = Typography().Title1Heavy)
        SpacerH(8)
        Text(UserReposytory.Email, style = Typography().HeadlineRegular, color = Placeholder)
        SpacerH(23)

        Row(modifier = Modifier.fillMaxWidth().height(64.dp).clickable{

        },
            verticalAlignment = Alignment.CenterVertically){
            Image(bitmap = ImageBitmap.imageResource(R.drawable.zakaz),
                contentDescription = null,
                modifier = Modifier.size(32.dp))

            SpacerW(20)

            Text("Мои заказы", style = Typography().Title3Semibold,
                color = Black)
        }

        Row(modifier = Modifier.fillMaxWidth().height(64.dp).padding(end=15.dp), verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {

            Row(modifier = Modifier.height(64.dp),verticalAlignment = Alignment.CenterVertically){
                Image(bitmap = ImageBitmap.imageResource(R.drawable.settings),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp))

                SpacerW(20)

                Text("Уведомления", style = Typography().Title3Semibold,
                    color = Black)
            }

            Toggle(stateToggle) {
                stateToggle = !stateToggle
                 UserReposytory.Notification = stateToggle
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