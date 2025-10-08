package com.example.kotlincoroutines

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlin.concurrent.thread

fun main(){
    println("Main starts: ${Thread.currentThread().name}")

    GlobalScope.launch {
        //creates a background coroutine that runs on a background thread
        println("Background work starts : ${Thread.currentThread().name}")

        Thread.sleep(1000)
        //this sleep blocks the entire thread, so if any other coroutine is operating in the same
        //thread, it gets blocked as well!

        //solution -> use delay function. this does not blocks the thread it is operating in


        println("Background work ends : ${Thread.currentThread().name}")
    }

    /**
     * we see that the lines under globalscope are not printed.
     * this is coz, when a coroutine is launched, the application do not know that
     * it has to wait for the coroutine to end its work by default.**
    */

    //Solution ->
    Thread.sleep(2000)

    //This statement basically blocks main thread and waits for coroutine to finish
    //we see the coroutine runs for 1 second, and we made our app to run for 2s

    //but this is not practically right... and useless for any real project


    //So, solution...


    println("Main ends: ${Thread.currentThread().name}")
}
