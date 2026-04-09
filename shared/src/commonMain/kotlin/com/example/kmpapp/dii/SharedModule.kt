package com.example.kmpapp.dii

import com.example.kmpapp.domain.GreetingUseCase
import org.koin.dsl.module

val sharedModule = module {
    single { GreetingUseCase() }
}

