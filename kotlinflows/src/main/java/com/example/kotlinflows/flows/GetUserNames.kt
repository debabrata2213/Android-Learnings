package com.example.kotlinflows.flows

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main()= runBlocking{
    getUserNames().forEach {
        println(it)
    }
    println("end main")
}

/**
 * this getusernames is a suspend function.
 * until and unless it gets all data, it will not return the list
 * this is inefficient
 */
suspend fun getUserNames(): List<String>{
    val list= mutableListOf<String>()
    list.add(getUser(1))
    list.add(getUser(2))
    list.add(getUser(3 ))
    return list
}
suspend fun getUser(id:Int): String{
    delay(1000)
    return "User $id"
}