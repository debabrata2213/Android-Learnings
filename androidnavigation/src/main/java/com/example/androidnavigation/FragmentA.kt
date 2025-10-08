package com.example.androidnavigation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.navigation.fragment.findNavController
import com.example.androidnavigation.model.User

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [FragmentA.newInstance] factory method to
 * create an instance of this fragment.
 */
class FragmentA : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_a, container, false)
        val sendbtn: Button=view.findViewById(R.id.sendbutton)
        sendbtn.setOnClickListener {
            val firstname: TextView=view.findViewById(R.id.firstname)
            val lastname: TextView=view.findViewById(R.id.lastname)
            val user= User(firstname.text.toString(),lastname.text.toString())

            val action= FragmentADirections.actionFragmentAToFragmentB(user)
            findNavController().navigate(action)

        }
        return view
    }

}