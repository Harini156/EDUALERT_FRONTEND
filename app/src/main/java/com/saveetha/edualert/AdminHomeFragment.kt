package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.fragment.app.Fragment

class AdminHomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_admin_home, container, false)

        val studentCard = view.findViewById<LinearLayout>(R.id.messageStudentsCard)
        val staffCard = view.findViewById<LinearLayout>(R.id.messageStaffCard)
        val allCard = view.findViewById<LinearLayout>(R.id.messageAllCard)


        // Navigate to Student Message Fragment
        studentCard.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, AdminStudent())
                .addToBackStack(null)
                .commit()
        }

        // Navigate to Staff Message Fragment
        staffCard.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, AdminStaf())
                .addToBackStack(null)
                .commit()
        }

        // Navigate to All Message Fragment
        allCard.setOnClickListener {
            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, AdminSendMsg())
                .addToBackStack(null)
                .commit()
        }

        // 🔹 Profile Icon → Go to AdminProfileFragment


        return view
    }
}
