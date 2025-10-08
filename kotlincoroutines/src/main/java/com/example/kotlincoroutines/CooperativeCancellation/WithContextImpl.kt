package com.example.kotlincoroutines.CooperativeCancellation

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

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
                withContext(NonCancellable) {
                    delay(1000)  //usually we do not use suspending functions in finally
                    println("Closing Resources in finally")
                }
            }
        }
        println("Background work ends : ${Thread.currentThread().name}")

    }
    //after printing some values, coroutine gets cancelled
    delay(3000)
    job.cancelAndJoin()

    println("Main ends: ${Thread.currentThread().name}")//main thread
}