package com.example.kotlincoroutines.CooperativeCancellation

import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()  =  runBlocking {
    println("Main starts: ${Thread.currentThread().name}")

    val job: Job= launch {//Thread

        println("Background work starts : ${Thread.currentThread().name}")///Thread : main

        for (i in 0..20) {
            print("$i, ")
//            Thread.sleep(500)//this does not make the coroutine cooperative(cancellable)

            //instead, use ->
            delay(500)
        }
        println("Background work ends : ${Thread.currentThread().name}")

    }
    //after printing some values, coroutine gets cancelled
    delay(3000)
    job.cancelAndJoin()

    println("Main ends: ${Thread.currentThread().name}")//main thread
}