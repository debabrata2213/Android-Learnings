package com.example.tweets

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.quotify.R

class MainActivity : AppCompatActivity() {

    lateinit var mainViewModel: MainViewModel

    private val tweetText: TextView
        get() = findViewById(R.id.quoteText)

    private val tweetAuthor: TextView
        get() = findViewById(R.id.quoteAuthor)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //under viewmodelfactory, we pass application
        //this is because application will not be destroyed until closed
        mainViewModel = ViewModelProvider(this, MainViewModelFactory(application))[MainViewModel::class.java]

        setTweet(mainViewModel.getTweet())

    }

    fun setTweet(tweet: Tweet){
        tweetText.text = tweet.text
        tweetAuthor.text = tweet.author
    }

    fun onPrevious(view: View){
        setTweet(mainViewModel.prevTweet())
    }

    fun onNext(view: View){
        Toast.makeText(this, "Button clicked from XML!", Toast.LENGTH_SHORT).show()
        setTweet(mainViewModel.nextTweet())
    }

    fun onShare(view: View){
        val intent = Intent(Intent.ACTION_SEND)
        intent.type="text/plain"
        intent.putExtra(Intent.EXTRA_TEXT,mainViewModel.getTweet().text)
        startActivity(intent)
    }
}