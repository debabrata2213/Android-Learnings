package com.example.kotlinflows.flows

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()= runBlocking {
    val job1: Job= GlobalScope.launch {
            producer()
                .onStart {
                    emit(0)//manually emitting values
                    println("Flow started")
                }
                .onCompletion {
                    println("Flow completed")
                }
                .onEach {
                    println("About to emit : ${it.toString()}")
                }
                .collect{
                println("Data-1 : ${it.toString()}")
            }
    }

    job1.join()
    print("")
}
