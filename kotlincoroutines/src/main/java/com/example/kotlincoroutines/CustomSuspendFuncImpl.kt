package com.example.kotlincoroutines

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()  =  runBlocking {

    println("Main starts: ${Thread.currentThread().name}")

        mySuspendFunc(2000)//call custom suspend function


    println("Main ends: ${Thread.currentThread().name}")//main thread
}

suspend fun mySuspendFunc(time: Long){
    delay(time)
}