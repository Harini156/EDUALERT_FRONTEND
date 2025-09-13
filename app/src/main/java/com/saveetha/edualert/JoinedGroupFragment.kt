package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.saveetha.edualert.R

class JoinedGroupFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_joined_group, container, false)

        // Views
        val successIcon: ImageView = view.findViewById(R.id.successIcon)
        val successMessage: TextView = view.findViewById(R.id.successMessage)
        val welcomeText: TextView = view.findViewById(R.id.welcomeText)
        val groupName: TextView = view.findViewById(R.id.groupName)
        val enterGroupBtn: Button = view.findViewById(R.id.enterGroupBtn)

        // Example: dynamically change group name if passed from arguments
        arguments?.getString("GROUP_NAME")?.let { name ->
            groupName.text = "Group: $name"
        }

        // Button click action
        enterGroupBtn.setOnClickListener {
            // Navigate to group chat / members list
            Toast.makeText(requireContext(), "Entering group...", Toast.LENGTH_SHORT).show()

            // Example Navigation (if using Navigation Component)
            // findNavController().navigate(R.id.action_joinedGroupFragment_to_groupChatFragment)
        }

        return view
    }
}
