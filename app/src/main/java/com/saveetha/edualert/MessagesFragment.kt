package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MessagesFragment : Fragment() {

    private lateinit var rvMessages: RecyclerView
    private val studentDept = "CSE"   // Example: logged-in student dept
    private val studentYear = "3"     // Example: logged-in student year

    private val messagesList = listOf(
        MessageStaff("Dept Notice", "CSE Dept meeting at 4 PM", dept="CSE"),
        MessageStaff("Year Notice", "3rd Year project submission", year="3"),
        MessageStaff("General", "College fest starts tomorrow"),
        MessageStaff("Dept+Year", "CSE 3rd Year lab rescheduled", dept="CSE", year="3")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_messages, container, false)
        rvMessages = view.findViewById(R.id.rvMessages)
        rvMessages.layoutManager = LinearLayoutManager(requireContext())

        // Filter messages for this student
        val filteredMessages = messagesList.filter { msg ->
            (msg.dept == null && msg.year == null) ||
                    (msg.dept != null && msg.dept == studentDept && msg.year == null) ||
                    (msg.year != null && msg.year == studentYear && msg.dept == null) ||
                    (msg.dept != null && msg.dept == studentDept && msg.year != null && msg.year == studentYear)
        }

        rvMessages.adapter = MessageStaffAdapter(filteredMessages)






        return view
    }
}
