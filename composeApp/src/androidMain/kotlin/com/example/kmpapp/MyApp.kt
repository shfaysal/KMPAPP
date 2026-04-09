package com.example.kmpapp

import android.app.Application
import com.example.kmpapp.dii.initKoin
import com.example.kmpapp.platform.androidPlatformModule

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(androidPlatformModule)
    }
}