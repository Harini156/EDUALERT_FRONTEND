package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ViewTasksFragment(private val isStaff: Boolean = false) : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TaskAdapter
    private lateinit var taskList: MutableList<TaskModel>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view_tasks, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewTasks)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Dummy data (replace with backend data)
        taskList = mutableListOf(
            TaskModel("Submit Report", "Submit final report to mentor.", "2025-08-15"),
            TaskModel("Prepare Slides", "Create PowerPoint for final demo.", "2025-08-20")
        )

        adapter = TaskAdapter(taskList, isStaff)
        recyclerView.adapter = adapter

        return view
    }
}
