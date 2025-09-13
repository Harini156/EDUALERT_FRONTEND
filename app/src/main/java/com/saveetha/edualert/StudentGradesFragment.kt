package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentGradesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TaskGradesAdapter
    private lateinit var taskList: ArrayList<TaskGradesModel>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_student_grades, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewGrades)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Sample data (replace with backend data)
        taskList = arrayListOf(
            TaskGradesModel("Submit Report", "Submit final report to mentor", "2025-08-15", "A", "Excellent report!"),
            TaskGradesModel("Prepare Slides", "Create PowerPoint for final demo", "2025-08-20", "B+", "Good effort, improve visuals.")
        )

        adapter = TaskGradesAdapter(taskList)
        recyclerView.adapter = adapter

        return view
    }
}
