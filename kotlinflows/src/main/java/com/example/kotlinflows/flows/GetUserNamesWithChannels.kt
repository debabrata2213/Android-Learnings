package com.example.kotlinflows.flows

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

val channel = Channel<Int>()

fun main()= runBlocking{

    val pjob=producer()
    val cjob=consumer()

    pjob.join()
    cjob.join()//even if this line is commented, data is produced

    println("end main")
}

private fun CoroutineScope.producer(): Job= launch {
        channel.send(1)
        channel.send(2)
}
private fun CoroutineScope.consumer(): Job= launch {
        println(channel.receive())
        println(channel.receive())
}

