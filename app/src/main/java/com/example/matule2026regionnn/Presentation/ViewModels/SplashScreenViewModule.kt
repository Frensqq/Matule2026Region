package com.example.matule2026regionnn.Presentation.ViewModels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Presentation.Navigate.NavigationRoutes
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashScreenViewModule(): ViewModel() {

    fun launch(controller: NavHostController){
        viewModelScope.launch {
            delay(2000)
            Log.e("UserRepository.act Splash", UserReposytory.act.toString())
        }
        if (UserReposytory.act == 0){
            controller.navigate(NavigationRoutes.SINGPASS)
        }
        if (UserReposytory.act == 1){
            controller.navigate(NavigationRoutes.CREATEPIN)
        }
    }


}