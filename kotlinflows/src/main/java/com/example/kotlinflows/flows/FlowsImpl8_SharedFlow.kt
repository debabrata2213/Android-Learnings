package com.example.kotlinflows.flows


import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main()= runBlocking {

    val sharedFlow = MutableSharedFlow<Int>()

    val producerJob = launch {
        newproducer(sharedFlow)
    }

    val job1: Job= launch {
        sharedFlow
            .collect {
                println("Data consumer 1: ${it.toString()}")
            }
    }

    val job2: Job= launch {
        sharedFlow
            .collect {
                println("Data consumer 2: ${it.toString()}")
            }
    }
    delay(4000)
    job1.cancel()
    job2.cancel()
    producerJob.cancel()
    print("")
}

suspend fun newproducer(flow: MutableSharedFlow<Int>) {
    println("Producer Thread: ${Thread.currentThread().name}")
    val items = listOf(1, 2, 3, 4, 5)
    for (item in items) {
        flow.emit(item)
    }
}