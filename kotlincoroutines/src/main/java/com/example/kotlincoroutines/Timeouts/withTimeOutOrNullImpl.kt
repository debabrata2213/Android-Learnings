package com.example.kotlincoroutines.Timeouts

import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull

fun main()= runBlocking{
    println("Main starts: ${Thread.currentThread().name}")

    val res: String? = withTimeoutOrNull(100000) {
        for (i in 1..20) {
            print("$i, ")
            delay(300)
        }

        "\nFinished"

    }
    println(res)

    //this function withtimeoutornull does not throw any exception
    //so no exception handling needed

    println("Main ends: ${Thread.currentThread().name}")
}