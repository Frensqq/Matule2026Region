package com.example.matule2026regionnn.Presentation.ViewModels

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImagePainter
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Domain.UseCase.UseCase
import com.example.matule2026regionnn.Presentation.State.MainState
import com.example.networklibrary.data.remote.PBApiServis
import com.example.networklibrary.domain.model.NetworkResult
import com.example.networklibrary.domain.model.RequestCart
import com.example.networklibrary.domain.model.RequestOrder
import com.example.networklibrary.domain.model.RequestProjectImage
import kotlinx.coroutines.launch

class MainViewModel(private val UseCase: UseCase): ViewModel() {

    private val _state = mutableStateOf(MainState())
    val state: MainState get() = _state.value

    fun updateState(newState: MainState){
        _state.value = newState
    }

    fun getImage(collectionId:String, id: String, image:String): String {
        val imageUrl = PBApiServis.getImageUrl(collectionId,id,image)
        return imageUrl
    }

    fun GetProducts(filter: String){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.listProduct(filter)){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ListProduct = res.data.items))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success GetProducts", "count items = ${res.data.totalItems}")
                }
                is NetworkResult.Error -> {

                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error GetProducts", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {

                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet GetProducts", "NoInternet")
                }

            }
        }
    }

    fun CreateBucket(id: String, count: Int){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.createBucket(
                RequestCart(
                    UserReposytory.UserId,
                    product_id  = id,
                    count = count
                )
            )){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ResponseCart = res.data))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success GetBucket", "id items = ${res.data.id}")
                    listBucket()
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.details.toString())
                    Log.e("Error GetBucket", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet GetBucket", "NoInternet")
                }
            }
        }
    }

    fun CreateOrder(id: String, count: Int){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.createOrder(
                RequestOrder(
                    UserReposytory.UserId,
                    product_id  = id,
                    count = count
                )
            )){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ResponseOrder = res.data))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success CreateOrder", "id items = ${res.data.id}")
                    ListOrder()
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error CreateOrder", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet CreateOrder", "NoInternet")
                }
            }
        }
    }

    fun CreateProject() {
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.createProject(
                RequestProjectImage(
                    _state.value.name,
                    _state.value.Type,
                    UserReposytory.UserId,
                    _state.value.dateStart,
                    _state.value.dateEnd,
                    _state.value.Size,
                    _state.value.description,
                    _state.value.Type,
                    _state.value.ImageUri,
                )
            )) {
                is NetworkResult.Success -> {
                    _state.value = _state.value.copy(
                        IsLoading = false,
                        Error = null,
                        Success = true,
                    )
                    Log.d("Success CreateProject", "Project created with id: ${res.data.id}")
                    ListProject()
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error CreateProject", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet CreateProject", "NoInternet")
                }
            }
        }
    }

    fun ListProject(){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.listProject(
                null
            )){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ResponsesProject = res.data.items, OrdersCreated = true))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success ListProject", "id items = ${res.data.totalItems}")
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error ListProject", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet ListProject", "NoInternet")
                }
            }
        }
    }

    fun ListOrder(){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.listOrders(
                "user_id = '${UserReposytory.UserId}'"
            )){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ResponsesOrders = res.data.items, OrdersCreated = true))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success ListOrder", "id items = ${res.data.totalItems}")
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error ListOrder", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet ListOrder", "NoInternet")
                }
            }
        }
    }

    fun RedactBucket(idBucket: String, id: String, count: Int){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.redactBucket(
                idBucket,
                RequestCart(
                    UserReposytory.UserId,
                    product_id  = id,
                    count = count
                )
            )){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ResponseCart = res.data))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success RedactBucket", "id items = ${res.data.id}")
                    listBucket()
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error RedactBucket", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet RedactBucket", "NoInternet")
                }
            }
        }
    }

    fun DeleteBucket(id: String){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.deleteBucket(
                id
            )){
                is NetworkResult.Success ->{
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success daleteBucket", "deleted")

                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error daleteBucket", res.error.details.toString())
                    listBucket()
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet daleteBucket", "NoInternet")
                }
            }
        }
    }

    fun listBucket(){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.listBucket(
                "user_id = '${UserReposytory.UserId}'"
            )){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ResponsesCart = res.data.items))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success listBucket", "count items = ${res.data.totalItems}")
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error listBucket", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet listBucket", "NoInternet")
                }
            }
        }
    }

    fun GetDescriptionProducts(id: String){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.descriptionProduct(id)){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(Product = res.data))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success GetDescriptionProducts", "count items = ${res.data.id}")
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error GetDescriptionProducts", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {

                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet GetDescriptionProducts", "NoInternet")
                }

            }
        }
    }

    fun GetPromo(){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.promoAndNews()){
                is NetworkResult.Success ->{
                    updateState(_state.value.copy(ListNews = res.data.items))
                    _state.value = _state.value.copy(IsLoading = false, Error = null)
                    Log.d("Success GetPromo", "count items = ${res.data.totalItems}")
                }
                is NetworkResult.Error -> {

                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("Error GetPromo", res.error.details.toString())
                }
                is NetworkResult.NoInternet -> {

                    _state.value = _state.value.copy(IsLoading = false, Error = "NoInternet")
                    Log.e("NoInternet GetPromo", "NoInternet")
                }

            }
        }
    }
}