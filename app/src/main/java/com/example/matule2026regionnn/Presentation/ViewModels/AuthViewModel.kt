package com.example.matule2026regionnn.Presentation.ViewModels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Domain.UseCase.UseCase
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import com.example.matule2026regionnn.Presentation.State.AuthState
import com.example.networklibrary.domain.model.ConfirmPasswordReset
import com.example.networklibrary.domain.model.NetworkResult
import com.example.networklibrary.domain.model.OTPRequest
import com.example.networklibrary.domain.model.PassReset
import com.example.networklibrary.domain.model.RequestAuth
import com.example.networklibrary.domain.model.RequestRegister
import kotlinx.coroutines.launch

class AuthViewModel(private val UseCase: UseCase): ViewModel() {

    private val _state = mutableStateOf(AuthState())
    val state: AuthState get() = _state.value

    fun updateState(newState: AuthState){
        _state.value = newState
    }

    fun obraz(){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.promoAndNews()) {
                is NetworkResult.Success ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = null)
                    Log.d("Success", "count items = ${res.data.totalItems}")
                }
                is NetworkResult.NoInternet ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
                    Log.e("NoInternet", "NoInternet")
                }
                is NetworkResult.Error ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = res.error.message)
                    Log.e("Error", res.error.details.toString())
                }
            }
        }
    }

    fun AuthUser(controller: NavHostController){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.authorizationUser(
                RequestAuth(
                    _state.value.email,
                    _state.value.password)
            )) {
                is NetworkResult.Success ->{
                    UserReposytory.Token = res.data.token
                    UserReposytory.UserId = res.data.record.id
                    UserReposytory.Email  = res.data.record.email
                    UserReposytory.act = 1
                    Log.d("ACT", UserReposytory.act.toString() )
                    _state.value = _state.value.copy(IsLoading =false , Error = null)
                    updateState(state.copy(email = "", password = ""))
                    Log.d("Auth Success", "UserToken = ${res.data.token}")
                    controller.navigate(NavigationRoutes.MAINSCREEN)
                }
                is NetworkResult.NoInternet ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
                    Log.e("Auth NoInternet", "NoInternet")
                }
                is NetworkResult.Error ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = res.error.message)
                    Log.e("Auth Error", res.error.details.toString())
                }
            }
        }
    }

    fun RegistrationUser(controller: NavHostController){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.registration(
                RequestRegister(
                    _state.value.email,
                    _state.value.password,
                    _state.value.passwordConfirm,
                    _state.value.name,
                    _state.value.surname,
                    _state.value.patronymic,
                    _state.value.date,
                    _state.value.gender
                )
            )) {
                is NetworkResult.Success ->{
                    UserReposytory.UserId = res.data.id
                    UserReposytory.Email  = _state.value.email
                    updateState(state.copy(email = "", password = ""))
                    _state.value = _state.value.copy(IsLoading =false , Error = null)
                    Log.d("Reg Success", "UserId = ${res.data.id}")
                    controller.navigate(NavigationRoutes.CREATEPIN)
                }
                is NetworkResult.NoInternet ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
                    Log.e("Reg NoInternet", "NoInternet")
                }
                is NetworkResult.Error ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = res.error.message)
                    Log.e("Reg Error", res.error.details.toString())
                }
            }
        }
    }

    fun OTPReq(){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.OTPRequest(
                PassReset(
                    state.email
                )
            )) {
                is NetworkResult.Success ->{
                    updateState(state.copy( otpID = res.data.otpId))
                    _state.value = _state.value.copy(IsLoading =false , Error = null)
                    Log.d("OTPRequest Success", "Success ${res.data.otpId}")
                }
                is NetworkResult.NoInternet ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
                    Log.e("OTPRequest NoInternet", "NoInternet")
                }
                is NetworkResult.Error ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = res.error.message)
                    Log.e("OTPRequest Error", res.error.details.toString())
                }
            }
        }
    }
    fun OTPRes(controller: NavHostController){
        viewModelScope.launch {
            _state.value = _state.value.copy(IsLoading = true, Error = null)
            when(val res = UseCase.OTPAuth(
                OTPRequest(
                    state.otpID,
                    state.OTPCode
                )
            )) {
                is NetworkResult.Success ->{
                    updateState(state.copy( otpID = "", OTPCode = "", email = ""))
                    _state.value = _state.value.copy(IsLoading =false , Error = null)
                    Log.d("OTPRes", "Success")
                    controller.navigate(NavigationRoutes.MAINSCREEN)
                }
                is NetworkResult.NoInternet ->{
                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
                    Log.e("OTPRes NoInternet", "NoInternet")
                }
                is NetworkResult.Error -> {
                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
                    Log.e("OTPRes Error", res.error.details.toString())
                }
            }
        }
    }

//    fun PasswordReset(){
//        viewModelScope.launch {
//            _state.value = _state.value.copy(IsLoading = true, Error = null)
//            when(val res = UseCase.PasswordReset(
//                PassReset(
//                    state.email
//                )
//            )) {
//                is NetworkResult.Success ->{
//                    _state.value = _state.value.copy(IsLoading =false , Error = null)
//                    Log.d("PassRess Success", "Request sends email")
//                }
//                is NetworkResult.NoInternet ->{
//                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
//                    Log.e("PassRess NoInternet", "NoInternet")
//                }
//                is NetworkResult.Error ->{
//                    _state.value = _state.value.copy(IsLoading =false , Error = res.error.message)
//                    Log.e("PassRess Error", res.error.details.toString())
//                }
//            }
//        }
//    }
//    fun PasswordResetConfirm(){
//        viewModelScope.launch {
//            _state.value = _state.value.copy(IsLoading = true, Error = null)
//            when(val res = UseCase.ConfirmPasswordReset(
//                ConfirmPasswordReset(
//                    token = _state.value.Code,
//                    password =  _state.value.password,
//                    passwordConfirm =  _state.value.passwordConfirm
//                )
//            )) {
//                is NetworkResult.Success ->{
//                    updateState(state.copy( Code = "", password = ""))
//                    _state.value = _state.value.copy(IsLoading =false , Error = null)
//                    Log.d("PassRessConf Success", "Password is change")
//                }
//                is NetworkResult.NoInternet ->{
//                    _state.value = _state.value.copy(IsLoading =false , Error = "NoInternet")
//                    Log.e("PassRessConf NoInternet", "NoInternet")
//                }
//                is NetworkResult.Error -> {
//                    _state.value = _state.value.copy(IsLoading = false, Error = res.error.message)
//                    Log.e("PassRessConf Error", res.error.details.toString())
//                }
//            }
//        }
//    }



}