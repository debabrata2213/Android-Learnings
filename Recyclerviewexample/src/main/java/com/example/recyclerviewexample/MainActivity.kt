package com.example.recyclerviewexample

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.ArrayList

class MainActivity : AppCompatActivity(), MenuAdapter.OnClickListener {

    val menuitems= ArrayList<MenuItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setupMenuItems(this)

        //get the recycler view
        val recyclerView: RecyclerView=findViewById(R.id.mRecyclerView)

        recyclerView.layoutManager= LinearLayoutManager(this)

        val adapter= MenuAdapter(menuitems,this)
        //setup the recycler view with the adapter
        recyclerView.adapter=adapter

        val button: Button=findViewById(R.id.button)
        button.setOnClickListener {
            val newItem= MenuItem("Test","T","Item",R.drawable.ic_launcher_background)
            menuitems.add(newItem)
            adapter.setData(menuitems.toList())//new list copy
            Log.d("Add","Added item")
        }

    }
    fun setupMenuItems(context: Context){
        val titles = context.resources.getStringArray(R.array.icon_names)

        for(title in titles){
            val subtitle1=title.firstOrNull()?.toString()?:""
            val subtitle2 = "Item"
            val image=R.drawable.ic_launcher_foreground

            val item= MenuItem(title,subtitle1,subtitle2,image)
            menuitems.add(item)
        }
    }

    override fun onItemClick(position: Int) {
        val item=menuitems[position]
        Toast.makeText(
            this,
            item.title,
            Toast.LENGTH_SHORT
        ).show()



    }
}