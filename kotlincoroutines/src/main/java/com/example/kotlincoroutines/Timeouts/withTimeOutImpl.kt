package com.example.kotlincoroutines.Timeouts

import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlin.concurrent.thread

fun main()= runBlocking{
    println("Main starts: ${Thread.currentThread().name}")

    withTimeout(1000){
        try {
            for (i in 1..30) {
                print("$i, ")
                delay(300)
            }
        }
        catch (ex: TimeoutCancellationException){
            println("${ex.message}")
        }
    }
    //as program executes even after withTimeOut time, we get an exception
    //TimeoutCancellationException, a subclass of CancellationException

    println("Main ends: ${Thread.currentThread().name}")
}