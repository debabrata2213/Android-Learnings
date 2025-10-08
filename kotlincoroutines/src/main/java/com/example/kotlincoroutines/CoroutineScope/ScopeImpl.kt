package com.example.kotlincoroutines.CoroutineScope

import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    //this keyword refers to coroutinescope

    println("Runblocking :  $this")
    //output - BlockingCoroutine{Active}@5b87ed94
        //Active shows that when the statement was executed the coroutine was active
        //the value next to it represents hex value of the object

    launch{
        println("launch: $this")
        //StandaloneCoroutine
        launch {
            println("Child launch: $this")

        }
    }
    async{
        println("async: $this")
        //DeferredCoroutine
    }

    println("")

}