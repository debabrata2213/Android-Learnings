package com.example.kotlincoroutines.CoroutineScope

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking{//Thread : main

    //without parameter -> confined -> confined dispatcher.
    launch() {
        //inherits dispatcher from it's immediate parent
        println("C1: ${Thread.currentThread().name}")//Thread : Main
    }

    //with parameter -> Dispatchers.Default, similar to GlobalScope.launch
    launch (Dispatchers.Default){
        //creates coroutine at application level
        //executes on a separate background thread
        println("C2: ${Thread.currentThread().name}")//Thread : T1
        //default-dispatcher

        delay(1000)

        println("C2 after delay: ${Thread.currentThread().name}")//Thread : T1 or some other thread
    }

    //with parameter -> Dispatchers.Unconfined -> Unconfined Dispatcher
    launch(Dispatchers.Unconfined) {
        //inherits dispatcher from immediate parent of runblocking
        //so it too executes in the main thread
        println("C3: ${Thread.currentThread().name}")//Thread : Main

        delay(1000)

        println("C3 after delay: ${Thread.currentThread().name}")//Thread : SOME OTHER THREAD
    }

    println("")
}