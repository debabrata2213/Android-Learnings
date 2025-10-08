package com.example.kotlinflows.flows

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

/**
 *  Note (id,isActive,title,description)
 *  Formatted_Note (isActive,title,description)
 *
 *  Task -> fetch notes as flow, convert titles to uppercase
 *
 */

fun main()= runBlocking {
    getNotes()
        .map {
            FormattedNote(it.isActive, it.title.uppercase(),it.description)
        }
        .filter {
            it.isActive
        }
        .collect {
            println("Note title: ${it.title}")
            println("Description: ${it.description}")
        }
    println("")
}


data class Note(val id:Int,val isActive: Boolean, val title: String, val description: String)
data class FormattedNote(val isActive: Boolean, val title: String, val description: String)

private fun getNotes(): Flow<Note>{
    val list= listOf(
        Note(1,true,"agenda","create presentation"),
        Note(2,true,"remaining","slides 2 and 5"),
        Note(3,false,"finished","ready to present")
    )
    return list.asFlow()
}