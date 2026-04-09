package com.example.kmpapp.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.kmpapp.domain.GreetingUseCase
import org.koin.compose.koinInject

@Composable
fun ProfileScreen(){

    val greetingUseCase : GreetingUseCase = koinInject()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){

        Text(greetingUseCase.message("profile"))
    }
}