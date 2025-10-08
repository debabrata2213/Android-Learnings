package com.example.kotlinflows.flows

import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main()= runBlocking {
    val job: Job= launch {
    val time = measureTimeMillis {
        /**
         *  newproducer()
         *             .collect {
         *                 delay(1500)
         *                 println("Data: ${it.toString()}")
         *             }
         *
         *
         *         this code results in 15 seconds (6+9). the producer produces faster than consumer
         */

        newproducer()
            .buffer(3)
            .collect {
                delay(1500)
                println("Data: ${it.toString()}")
            }
        }
        println(time) // time 10 seconds now

        //now, as items will be produced, they will be stored in a buffer of capacity 3
        //so performance is improved
    }


    print("")
}

private fun newproducer() = flow<Int>{
    val list = listOf(1,2,3,4,5,6)

    list.forEach {
        delay(1000)
        emit(it )
    }
}