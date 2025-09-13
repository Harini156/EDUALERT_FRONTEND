package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MembersFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var membersAdapter: MembersAdapter
    private val membersList = mutableListOf<Member>()

    private var loggedInUserName: String? = null
    private var loggedInUserRole: String? = null
    private var loggedInUserId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            loggedInUserName = it.getString("userName")
            loggedInUserRole = it.getString("role")
            loggedInUserId = it.getString("userId")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_members, container, false)
        recyclerView = view.findViewById(R.id.membersRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)

        loadMembers()
        return view
    }

    private fun loadMembers() {
        // Example group members data
        val allMembers = listOf(
            Member("Alice", "staff"),
            Member("Bob", "staff"),
            Member("Charlie", "student"),
            Member("David", "student"),
            Member("Eve", "student")
        )

        // Move logged-in user to the top
        val sorted = allMembers.sortedWith(compareByDescending<Member> {
            it.name == loggedInUserName || it.role == loggedInUserRole
        }).sortedWith(compareByDescending<Member> {
            if (loggedInUserRole == "staff") it.role == "staff" else it.role == "student"
        })

        membersList.clear()
        membersList.addAll(sorted)

        membersAdapter = MembersAdapter(membersList, loggedInUserName ?: "")
        recyclerView.adapter = membersAdapter
    }

    companion object {
        fun newInstance(role: String, userId: String, userName: String): MembersFragment {
            val fragment = MembersFragment()
            val bundle = Bundle()
            bundle.putString("role", role)
            bundle.putString("userId", userId)
            bundle.putString("userName", userName)
            fragment.arguments = bundle
            return fragment
        }
    }
}
