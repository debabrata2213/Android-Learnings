package com.example.kotlinflows.flows

import android.util.Log
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


fun main()= runBlocking {
    val job: Job= launch {
        val data: Flow<Int> = producer()
        data.collect{
            //if this block is commented, no data will be emitted
            println("Data: ${it.toString()}")
        }
    }

    //flow cancellation
    delay(3500)
    job.cancel()

    print("")
}

fun producer() = flow<Int>{
    val list = listOf(1,2,3,4,5,6)

    list.forEach {
        delay(1000)
        emit(it )
    }
}