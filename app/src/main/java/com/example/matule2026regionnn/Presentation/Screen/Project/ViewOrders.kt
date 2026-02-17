package com.example.matule2026regionnn.Presentation.Screen.Project

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import coil.size.Size
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.Screen.Main.TabNavigate
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.networklibrary.domain.model.RequestProjectImage
import com.example.uikit.Button.BigButton
import com.example.uikit.Components.SpacerH
import com.example.uikit.Components.TabBar
import com.example.uikit.Inputs.InputTextAndText
import com.example.uikit.Inputs.InputsImage
import com.example.uikit.Inputs.TitleAndErrorText
import com.example.uikit.Selects.DateSelect
import com.example.uikit.Selects.TextSelect
import com.example.uikit.UI.Typography

@Composable
fun ViewOrders(navController: NavHostController, viewModel: MainViewModel){
    val state = viewModel.state


    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {

        SpacerH(72)

        Text("Создать заказ", style = Typography().Title2Semibold)

        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 31.dp)
            .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {

            TextSelect("Тип одежды",
                state.Project?.category?:"",
                listValue = state.listCategory,
                onChangeValue = {},
                placeholder = "Выберите  тип"
            )

            InputTextAndText(
                state.Project?.title?:"",
                onChangeValue = {},
                false,false,"Введите название", null, "Название одежды"
            )

            DateSelect("Дата начала пошива", state.Project?.dateStart?:"",
                onChangeValue = {},
                placeholder = "--.--.----"
                )

            DateSelect("Дата Окончания пошива", state.Project?.dateEnd?:"",
                onChangeValue = {},
                placeholder = "--.--.----"
            )

            TextSelect("Размер",
                state.Project?.gender?:"",
                listValue = state.listSize,
                onChangeValue = {},
                placeholder = "Выберите  размер"
            )

            InputTextAndText(
                state.Project?.description_source?:"",
                onChangeValue = {},
                false,false,"example.com", null, "Источник описания"
            )


            TitleAndErrorText(false, {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(
                            viewModel.getImage(
                                state.Project?.collectionId!!,
                                state.Project?.id!!,
                                state.Project?.image!!
                            )
                        ).size(Size.ORIGINAL).build(),
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth,
                    modifier = Modifier.height(172.dp)
                )
            }, null, "Технический рисунок")


            SpacerH(33)

            BigButton("Назад", {
                navController.navigate(NavigationRoutes.ORDER)
            }, true)

            SpacerH(115)

        }
    }

    TabBar(state.cutrnetTabCategory) {
        if (state.cutrnetTabCategory != it){
            viewModel.updateState(state.copy(cutrnetTabCategory = it))
            TabNavigate(viewModel, navController)
        }
    }


}