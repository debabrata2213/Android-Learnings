package com.example.kotlincoroutines.CooperativeCancellation

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()  =  runBlocking {
    println("Main starts: ${Thread.currentThread().name}")

    val job: Job= launch {//Thread

        println("Background work starts : ${Thread.currentThread().name}")///Thread : main

        for (i in 0..20) {
            try{
                print("$i, ")
                delay(500)
            }
            catch (ex: CancellationException){
                println("Exception Caught : ${ex.message}")
            }
            finally {
                println("Closing Resources")
            }
        }
        println("Background work ends : ${Thread.currentThread().name}")

    }
    //after printing some values, coroutine gets cancelled
    delay(3000)
//    job.cancelAndJoin()
    job.cancel(CancellationException("Crash!"))
    job.join()

    println("Main ends: ${Thread.currentThread().name}")//main thread
}