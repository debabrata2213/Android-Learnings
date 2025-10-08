package com.example.kotlinflows.flows

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()= runBlocking {
    val job1: Job= GlobalScope.launch {
        val data: Flow<Int> = producer()
        data.collect{
            println("Data-1 : ${it.toString()}")
        }
    }

    val job2: Job= GlobalScope.launch {
        val data: Flow<Int> = producer()
        delay(2000)
        /*
         *  Even if this second consumer is delayed, it gets all data, from 1 to 6
         *  So, data is replayed. This is not in case of hot flows tho.
         */


        data.collect{

            println("Data-2 : ${it.toString()}")
        }
    }

    job1.join()
    job2.join()

    print("")
}
