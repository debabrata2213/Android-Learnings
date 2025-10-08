package com.example.kotlincoroutines

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

//main executes under main thread
fun main()  =  runBlocking {
        //launch new coroutine under main thread (blocks main thread)
        println("Main starts: ${Thread.currentThread().name}")
        //under main thread (under run blocking which is under main thread)

        GlobalScope.launch {//starts child coroutine in background thread , say T1
            println("Background work starts : ${Thread.currentThread().name}")//Thread T1

            delay(1000)//coroutine is suspended but T1 is free

            println("Background work ends : ${Thread.currentThread().name}")

        }

        delay(2000)//executes under main thread scope

        println("Main ends: ${Thread.currentThread().name}")//main thread
    }
