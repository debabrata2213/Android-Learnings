package com.example.viewpager.onboarding.screens

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.viewpager2.widget.ViewPager2
import com.example.viewpager.R

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [FirstScreen.newInstance] factory method to
 * create an instance of this fragment.
 */
class FirstScreen : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_first_screen, container, false)
        val viewpager=activity?.findViewById<ViewPager2>(R.id.viewPager2)


        val next: TextView=view.findViewById(R.id.next)
        //navigate to second screen
        next.setOnClickListener {
            //screens are indexed from 0, so 1 is second screen
            viewpager?.currentItem=1
        }

        return view
    }

}