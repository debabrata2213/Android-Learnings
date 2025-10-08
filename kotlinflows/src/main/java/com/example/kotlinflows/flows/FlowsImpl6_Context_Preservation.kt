package com.example.kotlinflows.flows

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

fun main()= runBlocking {
    launch {
    newproducer()
        .flowOn(Dispatchers.IO)
        .collect {
//            println("Data: ${it.toString()}")
            println("Collector Thread: ${Thread.currentThread().name}")
        }
    }
    println("")
}
private fun newproducer() = flow<Int>{
        val list = listOf(1,2,3,4,5,6)
        list.forEach {
            delay(1000)
            println("Emitter Thread: ${Thread.currentThread().name}")
            emit(it )
        }
}