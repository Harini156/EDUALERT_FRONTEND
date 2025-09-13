package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SubmittedTaskFragment : Fragment() {

    private lateinit var rvSubmissions: RecyclerView
    private lateinit var adapter: TaskSubmissionAdapter
    private val submissions = mutableListOf<TaskSubmission>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_submitted_task, container, false)
        rvSubmissions = view.findViewById(R.id.rvSubmissions)

        adapter = TaskSubmissionAdapter(requireContext(), submissions)
        rvSubmissions.layoutManager = LinearLayoutManager(requireContext())
        rvSubmissions.adapter = adapter

        // Sample data for testing
        submissions.add(TaskSubmission("1","101","S01","Vijay","Assignment1.pdf","", "2025-08-19"))
        submissions.add(TaskSubmission("2","101","S02","Arun","Assignment2.docx","", "2025-08-19"))
        adapter.notifyDataSetChanged()

        return view
    }
}
