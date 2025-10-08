package com.example.kotlinflows.flows

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking



fun main()= runBlocking {
    val job1: Job= GlobalScope.launch {
        val firstEl = producer().first()
        //returns first element of flow
        println(firstEl)

        val result = producer().toList()
        //returns in form of list
        println(result)

        producer()
            .map {
                //double each element
                it*2
            }
            .filter {
                //filter out elements
                it<=6
            }
            .collect {
                println("Modified Items : $it")
            }
    }


    job1.join()

    print("")
}
