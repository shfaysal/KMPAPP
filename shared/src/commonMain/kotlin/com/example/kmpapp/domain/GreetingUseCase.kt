package com.example.kmpapp.domain

import com.example.kmpapp.Greeting

class GreetingUseCase {
    fun message(screenName: String) : String {
        return "This is $screenName screen"
    }
}