package com.example.kmpapp.dii

import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module

fun initKoin(vararg platformModules: Module): KoinApplication {
    return startKoin {
        modules(
            sharedModule,
            *platformModules
        )
    }
}