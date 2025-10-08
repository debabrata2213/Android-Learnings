package com.example.tweets

import android.content.Context
import androidx.lifecycle.ViewModel
import com.google.gson.Gson

class MainViewModel(val context: Context): ViewModel() {
private var tweetList: Array<Tweet> = emptyArray()

    private var index = 3

    init {
        tweetList = loadTweetFromAssets()
    }

    private fun loadTweetFromAssets(): Array<Tweet> {
        val inputStream = context.assets.open("tweets.json")
        val size:Int = inputStream.available()
        val buffer = ByteArray(size)//define buffer
        inputStream.read(buffer)//read bytes from file and store in buffer
        inputStream.close()

        val json = String(buffer, Charsets.UTF_8)//convert byte array (buffer) to string
        //encoding in utf_8

        //parse the json
        val gson = Gson()
        //typecast the json to array of tweet
        return gson.fromJson(json, Array<Tweet>::class.java)

    }

    fun getTweet() = tweetList[index]

    fun nextTweet(): Tweet {
        if(index < tweetList.lastIndex){
            index++
        }
        return tweetList[index]
    }

    fun prevTweet(): Tweet{
        if (index > 0) {
            index--
        }
        return tweetList[index]
    }
}