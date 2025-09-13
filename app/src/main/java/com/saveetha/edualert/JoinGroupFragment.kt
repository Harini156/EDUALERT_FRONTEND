package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class JoinGroupFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate your layout
        val view = inflater.inflate(R.layout.fragment_join_group, container, false)

        val etGroupCode = view.findViewById<EditText>(R.id.etGroupCode)
        val btnJoinNow = view.findViewById<Button>(R.id.btnJoinNow)



        return view
    }
}
