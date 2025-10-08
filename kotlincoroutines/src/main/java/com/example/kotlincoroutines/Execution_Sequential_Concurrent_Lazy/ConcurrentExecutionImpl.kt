package com.example.kotlincoroutines.Execution_Sequential_Concurrent_Lazy

import kotlinx.coroutines.Deferred
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
//    val msgOne=msgone()
//    val msgTwo=msgtwo()

//    println("${msgOne+msgTwo}")
    //now what needs to be checked is that how these functions are being executed

    //lets check how much time is ela psed by executing these two functions
    val time = measureTimeMillis {
        val msgOne: Deferred<String> =async { msgone() }
        val msgTwo: Deferred<String> =async{msgtwo()}

        println(msgOne.await() + msgTwo.await())
    }

    println("Completed in $time")
    //we see 1 second in total.

}
