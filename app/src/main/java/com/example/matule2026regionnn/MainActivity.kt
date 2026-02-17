package com.example.matule2026regionnn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import com.example.matule2026regionnn.DI.networkModule
import com.example.matule2026regionnn.Domain.Repository.UserReposytory
import com.example.matule2026regionnn.Presentation.Navigate.Navigation
import com.example.matule2026regionnn.ui.theme.Matule2026RegionNNTheme
import com.example.networklibrary.network.monitor.AndroidNetworkMonitor
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin


class MainActivity : ComponentActivity() {

    private val isOnline = MutableStateFlow(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        startKoin {
            androidContext(this@MainActivity)
            modules(networkModule)
        }

        UserReposytory.init(this)

        val networkMonitor = AndroidNetworkMonitor(this)
        isOnline.value = networkMonitor.isConnected()

        setContent {
            Matule2026RegionNNTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Navigation(isOnline.value)
                }
            }
        }

        lifecycleScope.launch {
            while (true){
                isOnline.value = networkMonitor.isConnected()
                delay(2000)
            }
        }
    }
}

