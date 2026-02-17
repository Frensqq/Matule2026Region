package com.example.matule2026regionnn.DI

import com.example.matule2026regionnn.Domain.UseCase.UseCase
import com.example.matule2026regionnn.Presentation.ViewModels.AuthViewModel
import com.example.matule2026regionnn.Presentation.ViewModels.MainViewModel
import com.example.matule2026regionnn.Presentation.ViewModels.SplashScreenViewModule
import com.example.networklibrary.data.remote.PBApi
import com.example.networklibrary.data.remote.PBApiServis
import com.example.networklibrary.data.repository.PBRepositoryImpl
import com.example.networklibrary.domain.model.NetworkResult
import com.example.networklibrary.domain.repository.PBRepository
import com.example.networklibrary.network.monitor.AndroidNetworkMonitor
import com.example.networklibrary.network.monitor.NetworkMonitor
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val networkModule = module{
    single<PBApi> { PBApiServis.instance }
    single<NetworkMonitor> { AndroidNetworkMonitor(androidContext()) }

    single<PBRepository> { PBRepositoryImpl(
        get<PBApi>(),
        get<NetworkMonitor>(),
        androidContext()
    ) }

    factory { UseCase(get()) }

    viewModel{ AuthViewModel(get()) }
    viewModel{ MainViewModel(get()) }
    viewModel{ SplashScreenViewModule() }

}