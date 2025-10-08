package com.example.kotlincoroutines.CoroutineBuilders

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


//main executes under main thread
fun main()  =  runBlocking {
    //launch new coroutine under main thread (blocks main thread)
    println("Main starts: ${Thread.currentThread().name}")
    //under main thread (under run blocking which is under main thread)

    val job: Job= launch {//Thread : main

        println("Background work starts : ${Thread.currentThread().name}")///Thread : main

        delay(1000)//coroutine is suspended but T1 is free

        println("Background work ends : ${Thread.currentThread().name}")

    }

    //as we know, using delay is not right way
    //    delay(2000)//executes under main thread scope

    //instead, lets use Job Object's join function
    /*
    * The join function will wait for the coroutine to finish it's execution
    * and only after that the next statement will be executed.
     */

    job.join()

    println("Main ends: ${Thread.currentThread().name}")//main thread
}
