package com.example.kotlincoroutines.Execution_Sequential_Concurrent_Lazy

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {

    val time = measureTimeMillis {
        val msgOne=msgone()
        val msgTwo=msgtwo()

        println("${msgOne+msgTwo}")
    }

    println("Completed in $time")
    //we see almost 2 seconds, so 1 sec for each function.

}

suspend fun msgone(): String{
    delay(1000)
    return "Hello "
}

suspend fun msgtwo(): String{
    delay(1000)
    return "World!"
}