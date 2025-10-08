package com.example.kotlincoroutines.Execution_Sequential_Concurrent_Lazy

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {

        val msgOne: Deferred<String> =async(start = CoroutineStart.LAZY ) { strone() }
        val msgTwo: Deferred<String> =async(start = CoroutineStart.LAZY ){strtwo()}

        println(msgOne.await() + msgTwo.await())
}

suspend fun strone(): String{
        delay(1000)
        println("String One!")
        return "Hello "
}

suspend fun strtwo(): String{
        delay(1000)
        println("String Two!")
        return "World!"
}