package com.example.kmpapp.platform

import com.example.kmpapp.viewModel.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val androidPlatformModule = module {
    viewModelOf(::HomeViewModel)
}