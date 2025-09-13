package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class StaffProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout
        val view = inflater.inflate(R.layout.fragment_staff_profile, container, false)

        // Bind views
        val staffNameText: TextView = view.findViewById(R.id.staffNameText)
        val staffIdText: TextView = view.findViewById(R.id.staffIdText)
        val staffEmailText: TextView = view.findViewById(R.id.staffEmailText)
        val staffPhoneText: TextView = view.findViewById(R.id.staffPhoneText)

        // Example values (replace later with DB/API values)
        val staffName = "Dr. S. Kannan"
        val staffId = "STF001"
        val staffEmail = "staff@college.edu"
        val staffPhone = "+91 9876543210"

        // Set values to UI
        staffNameText.text = staffName
        staffIdText.text = staffId
        staffEmailText.text = staffEmail
        staffPhoneText.text = staffPhone

        return view
    }
}
