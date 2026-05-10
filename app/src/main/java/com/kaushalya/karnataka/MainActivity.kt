package com.kaushalya.karnataka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kaushalya.karnataka.data.KaushalyaRepository
import com.kaushalya.karnataka.ui.KaushalyaApp
import com.kaushalya.karnataka.ui.KaushalyaViewModel
import com.kaushalya.karnataka.ui.theme.KaushalyaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: KaushalyaViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return KaushalyaViewModel(KaushalyaRepository(applicationContext)) as T
                    }
                }
            )
            KaushalyaTheme {
                KaushalyaApp(viewModel)
            }
        }
    }
}
