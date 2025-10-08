package com.example.kotlincoroutines.CooperativeCancellation

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()  =  runBlocking {
    println("Main starts: ${Thread.currentThread().name}")

    val job: Job= launch(Dispatchers.Default) {//Thread
        println("Background work starts : ${Thread.currentThread().name}")///Thread : main

        for (i in 0..20) {

            if (!isActive){
                //break
                return@launch//exit the coroutine (refer to launch)
            }
            print("$i, ")
            Thread.sleep(500)
            //here using thread.sleep only for testing whether isActive is making coroutine cooperative or not
            //not using delay as that would make the coroutine cooperative
        }
        println("Background work ends : ${Thread.currentThread().name}")

    }
    //after printing some values, coroutine gets cancelled
    delay(3000)
    job.cancelAndJoin()

    println("Main ends: ${Thread.currentThread().name}")//main thread
}