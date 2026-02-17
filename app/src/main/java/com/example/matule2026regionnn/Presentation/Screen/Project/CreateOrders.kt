package com.example.matule2026regionnn.Presentation.Screen.Project

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.rememberAsyncImagePainter
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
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
fun CreateOrders(navController: NavHostController, viewModel: MainViewModel){
    val state = viewModel.state

    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            viewModel.updateState(state.copy(ImageUri = it))
        }
    }

    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally) {

        SpacerH(72)

        Text("Создать заказ", style = Typography().Title2Semibold)

        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 31.dp)
            .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {

            TextSelect("Тип одежды",
                state.Type,
                listValue = state.listCategory,
                onChangeValue = { viewModel.updateState(state.copy(Type = it)) },
                placeholder = "Выберите  тип"
            )

            InputTextAndText(
                state.name,
                onChangeValue = {viewModel.updateState(state.copy(name = it))},
                false,false,"Введите название", null, "Название одежды"
            )

            DateSelect("Дата начала пошива", state.dateStart,
                onChangeValue = {viewModel.updateState(state.copy(dateStart = it))},
                placeholder = "--.--.----"
                )

            DateSelect("Дата Окончания пошива", state.dateEnd,
                onChangeValue = {viewModel.updateState(state.copy(dateEnd = it))},
                placeholder = "--.--.----"
            )

            TextSelect("Размер",
                state.Size,
                listValue = state.listSize,
                onChangeValue = {viewModel.updateState(state.copy(Size = it))},
                placeholder = "Выберите  размер"
            )

            InputTextAndText(
                state.description,
                onChangeValue = {viewModel.updateState(state.copy(description = it))},
                false,false,"example.com", null, "Источник описания"
            )

            TitleAndErrorText(false, {
                InputsImage({pickImageLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )}, painter = rememberAsyncImagePainter(selectedImageUri)
                    ,selectedImageUri != null)
            }, null, "Технический рисунок")


            SpacerH(33)
            BigButton("Подтвердить", {
                viewModel.CreateProject()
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