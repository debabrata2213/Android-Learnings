package com.example.kotlincoroutines

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(){
    println("Main starts: ${Thread.currentThread().name}")

    GlobalScope.launch {
        println("Background work starts : ${Thread.currentThread().name}")//Thread T1

        delay(1000)//coroutine is suspended but T1 is free


        println("Background work ends : ${Thread.currentThread().name}")
        //For this above statement, the thread can be any thread, T1,T2, etc.
        //not necessarily T1

    }

    Thread.sleep(2000)

    //lets try calling delay here ->
//    delay(1000)
    //we get an error that delay is a suspend function

    //so how can delay be called here???
    //Solution -->

    runBlocking {//creates a coroutine that blocks the current main thread
        delay(2000)//waits for the coroutine to finish
    }



    println("Main ends: ${Thread.currentThread().name}")
}
