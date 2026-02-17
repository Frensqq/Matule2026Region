package com.example.matule2026regionnn.Presentation.State

import android.net.Uri
import com.example.networklibrary.domain.model.News
import com.example.networklibrary.domain.model.Product
import com.example.networklibrary.domain.model.ProductItem
import com.example.networklibrary.domain.model.Project
import com.example.networklibrary.domain.model.RequestProject
import com.example.networklibrary.domain.model.RequestProjectImage
import com.example.networklibrary.domain.model.ResponseAuth
import com.example.networklibrary.domain.model.ResponseCart
import com.example.networklibrary.domain.model.ResponseOrder
import com.example.networklibrary.domain.model.ResponsesCart
import com.example.networklibrary.domain.model.ResponsesOrders
import com.example.networklibrary.domain.model.ResponsesProject

data class MainState(

    val currentTab: String = "",
    val ShearchStr : String = "",
    var currentItem: String = "",

    val listCategory: List<String> = listOf("Популярные", "Женщинам", "Мужчинам", "Детям"),
    val listSize: List<String> = listOf("M", "S", "XS", "L","XL"),

    val currnetCategory: String = listCategory[0],
    val cutrnetTabCategory: String = "Главная",

    val Error: String? = null,
    val IsLoading : Boolean = false,
    val Success: Boolean = true,
    val ListProduct: List<ProductItem> = emptyList(),

    val ListNews: List<News> = emptyList(),

    val Product: Product? = null,
    val Project: Project? = null,
    val ResponseCart: ResponseCart? = null,
    val ResponseOrder: ResponseOrder? = null,
    val ResponsesOrders: List<ResponseOrder> = emptyList(),
    val ResponsesCart: List<ResponseCart> = emptyList(),
    val ResponsesProject: List<Project> = emptyList(),


    val OrdersCreated: Boolean = false,
    val RequestProject: RequestProjectImage? = null,

    val Type: String= "",
    val name: String= "",
    val dateStart: String= "",
    val dateEnd: String= "",
    val Size: String= "",
    val description: String= "",
    val ImageUri: Uri? = null,

    val stateProject: Boolean = false

    )