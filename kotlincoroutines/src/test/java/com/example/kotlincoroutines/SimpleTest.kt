package com.example.kotlincoroutines

import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Test

class SimpleTest {
    @Test
    fun myTest1() = runBlocking {
        mySuspendingFunc()
        Assert.assertEquals(10,5+5)
    }
}