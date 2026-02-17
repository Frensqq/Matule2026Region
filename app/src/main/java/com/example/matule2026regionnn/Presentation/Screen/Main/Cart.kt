package com.example.matule2026regionnn.Presentation.Screen.Main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.matule2026regionnn.Domain.Patterns.formatedDate
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.networklibrary.domain.model.ResponseOrder
import com.example.uikit.Button.BigButton
import com.example.uikit.Card.OrderClassOpen
import com.example.uikit.Components.Header
import com.example.uikit.Components.Modal
import com.example.uikit.Components.SpacerH
import com.example.uikit.UI.Typography

@Composable
fun Cart(navController: NavHostController, viewModel: MainViewModel){

    val state = viewModel.state
    var itogPrice = 0
    var price by remember { mutableStateOf(itogPrice) }


    LaunchedEffect(Unit) {
        viewModel.listBucket()
        viewModel.GetProducts("id != 'null'")
    }

    Column(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp)) {

        SpacerH(60)
        Header({navController.navigate(NavigationRoutes.MAINSCREEN)}) {
            state.ResponsesCart.forEach {
                viewModel.DeleteBucket(it.id)
            }
        }

        if (state.ResponsesCart.isEmpty()){

            Box(modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center) {
                Text(
                    "КОРЗИНА ПУСТА",
                    style = Typography().HeadlineMedium,
                )
            }
        }
        else {
            SpacerH(32)
            LazyColumn(modifier = Modifier.fillMaxWidth().padding(horizontal = 0.dp)) {
                items(state.ResponsesCart) { item ->
                    val index = state.ListProduct.mapNotNull { it.id }.indexOf(item.product_id)
                    cardCart(
                        state.ListProduct[index].title, state.ListProduct[index].price,
                        item.count, {
                            viewModel.RedactBucket(item.id, state.ListProduct[index].id, it)
                            viewModel.GetProducts("id != 'null'")
                        }) {
                        viewModel.DeleteBucket(item.id)
                    }
                    SpacerH(32)
                }
                item {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Сумма", style = Typography().Title2Semibold)

                        state.ResponsesCart.forEach { item ->
                            val index = state.ListProduct.mapNotNull { it.id }.indexOf(item.product_id)
                            itogPrice += item.count * state.ListProduct[index].price
                            price = itogPrice
                        }

                        Text(text = "$itogPrice ₽", style = Typography().Title2Semibold)
                    }
                }
            }
        }

    }
    Box(modifier = Modifier.fillMaxSize().padding(vertical = 32.dp, horizontal = 20.dp),
        contentAlignment = Alignment.BottomCenter) {
        BigButton(text = if (state.ResponsesCart.isEmpty()){
            "Выбрать товары"
        }else{
            "Перейти к оформлению заказа"
        },{
            if (state.ResponsesCart.isEmpty()){
                navController.navigate(NavigationRoutes.MAINSCREEN)
            }else{
                state.ResponsesCart.forEach { item ->
                    viewModel.CreateOrder(item.product_id, item.count)
                }

            }
        }, true
        )
    }
    Box(modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomCenter) {

        if (state.ResponseOrder != null){

            val date = formatedDate(state.ResponseOrder?.created?: System.currentTimeMillis().toString())

            OrderClassOpen(state.ResponseOrder?.id?:"Unknow", price.toString(),date,true,
                {},{},{},{
                    viewModel.updateState(state.copy(ResponseOrder = null))
                    navController.navigate(NavigationRoutes.MAINSCREEN)
                }) {
                state.ResponsesCart.forEach { item ->
                    val index = state.ListProduct.mapNotNull { it.id }.indexOf(item.product_id)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(state.ListProduct[index].title, style = Typography().CaptionRegular, modifier = Modifier.fillMaxWidth(0.7f))
                        Text("${item.count}x${state.ListProduct[index].price} ₽", style = Typography().CaptionRegular, )
                    }
                    SpacerH(8)

                }
            }
        }

    }

}