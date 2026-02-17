package com.example.matule2026regionnn.Presentation.Screen.Main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.uikit.Button.CartButtonsStack
import com.example.uikit.Card.PrimaryCard
import com.example.uikit.Components.CategoryMenu
import com.example.uikit.Components.Modal
import com.example.uikit.Components.SpacerH
import com.example.uikit.Components.TabBar
import com.example.uikit.Search.SmallSearch
import com.example.uikit.UI.Placeholder
import com.example.uikit.UI.Typography

@Composable
fun MainScreen(navController: NavHostController, viewModel: MainViewModel ){
    val state = viewModel.state

    var openModal by remember { mutableStateOf(false) }


    LaunchedEffect(state.currnetCategory, state.ShearchStr) {
        if (state.currnetCategory != "Популярные") {
            viewModel.GetProducts("type = '${state.currnetCategory}'")
        }
        else{
            viewModel.GetProducts("type != 'null'")
        }
        if (!state.ShearchStr.isEmpty()){
            viewModel.GetProducts("title ~ '${state.ShearchStr}'")

        }
    }
    LaunchedEffect(Unit) {
        viewModel.GetPromo()
        viewModel.listBucket()
    }
    LaunchedEffect(openModal) {
        if (!state.currentItem.isEmpty()){
            viewModel.GetDescriptionProducts(state.currentItem)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {

        Column(Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)) {

            SpacerH(72)
            SmallSearch(
                state.ShearchStr,
                onChangeValue = {
                    viewModel.updateState(state.copy(ShearchStr = it))
                },
                "Искать описание",
                {navController.navigate(NavigationRoutes.CART)}
            )
        }

        if (state.cutrnetTabCategory == "Главная"){
            PromoAndNews(state, viewModel)
        }

        SpacerH(32)

        if (state.cutrnetTabCategory == "Главная") {
            Text(
                "Каталог описаний",
                style = Typography().Title3Semibold,
                color = Placeholder,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            SpacerH(16)
        }

        CategoryMenu(
            state.listCategory,
            state.currnetCategory
        ) {
            viewModel.updateState(state.copy(currnetCategory = it))
        }

        SpacerH(24)

        LazyColumn(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
            items(state.ListProduct){item ->
                val index = state.ResponsesCart.mapNotNull { it.product_id }.indexOf(item.id)
                PrimaryCard(item.title ,index == -1,
                    {
                        if (index != -1){
                            viewModel.DeleteBucket(state.ResponsesCart[index].id)
                        }
                        else{
                            viewModel.CreateBucket(item.id, 1)
                        }
                    },{
                        openModal = true
                        viewModel.updateState(state.copy(currentItem = item.id))
                    },item.type, item.price.toString())
                SpacerH(20)
            }
            item{
                SpacerH(115)
            }
        }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom,)
    {
        if (state.cutrnetTabCategory == "Каталог") {
            var itogPrice = 0
            state.ResponsesCart.forEach { item ->
                val index = state.ListProduct.mapNotNull { it.id }.indexOf(item.product_id)
                itogPrice += item.count * state.ListProduct[index].price
            }

            Column(Modifier.height(179.dp).padding(horizontal = 20.dp)) {
                CartButtonsStack(
                    {
                        navController.navigate(NavigationRoutes.CART)
                    }, cost = itogPrice.toString()
                )
            }
        }
    }


    TabBar(state.cutrnetTabCategory) {

        if (state.cutrnetTabCategory != it){
            viewModel.updateState(state.copy(cutrnetTabCategory = it))
            TabNavigate(viewModel, navController)
        }

    }

    if (state.currentItem != "" && openModal) {
        if (!state.Product?.id.isNullOrEmpty()) {
            val index = state.ResponsesCart.mapNotNull { it.product_id }.indexOf(state.Product.id)
            Modal(
                state.Product.title,
                state.Product.approximateCost,
                state.Product.description,
                if (index == -1){"Добавить за ${state.Product.price} ₽"}
                else{"Убрать из корзины"},
                true, {
                    if (index != -1){
                        viewModel.DeleteBucket(state.ResponsesCart[index].id)
                        viewModel.updateState(state.copy(currentItem = ""))
                        openModal = false
                    }
                    else{
                        viewModel.CreateBucket(state.Product.id, 1)
                        viewModel.updateState(state.copy(currentItem = ""))
                        openModal = false
                    }
                }
            ) {
                viewModel.updateState(state.copy(currentItem = ""))
                openModal = false
            }
        }

    }
}