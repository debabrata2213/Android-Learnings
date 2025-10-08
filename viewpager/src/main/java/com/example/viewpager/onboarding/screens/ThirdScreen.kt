package com.example.viewpager.onboarding.screens

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.example.viewpager.R
import androidx.core.content.edit

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ThirdScreen.newInstance] factory method to
 * create an instance of this fragment.
 */
class ThirdScreen : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_third_screen, container, false)

        val viewpager=activity?.findViewById<ViewPager2>(R.id.viewPager2)


        val next: TextView=view.findViewById(R.id.finish)
        //navigate to second screen
        next.setOnClickListener {
            //screens are indexed from 0, so 1 is second screen
            findNavController().navigate(R.id.action_viewPagerFragment_to_homeFragment)
            onboardingFinished()
        }

        return view
    }
    private fun onboardingFinished(){
        //under a private file onboarding, put a value "finished" with value true
        val sharedPref = requireActivity().getSharedPreferences("onboarding", Context.MODE_PRIVATE)

        sharedPref.edit {
            putBoolean("Finished", true)
        }
    }

}