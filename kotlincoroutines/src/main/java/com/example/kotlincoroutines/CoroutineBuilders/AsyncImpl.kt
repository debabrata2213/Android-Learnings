package com.example.kotlincoroutines.CoroutineBuilders

import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()  =  runBlocking {
    //launch new coroutine under main thread (blocks main thread)
    println("Main starts: ${Thread.currentThread().name}")
    //under main thread (under run blocking which is under main thread)

    val jobDeferred: Deferred<String> = async {//Thread : main

        println("Background work starts : ${Thread.currentThread().name}")///Thread : main

        delay(1000)//coroutine is suspended but T1 is free

        println("Background work ends : ${Thread.currentThread().name}")

        "Async"
    }

//    jobDeferred.join()

      val num: String= jobDeferred.await()

    println("Main ends: ${Thread.currentThread().name}")//main thread
}
