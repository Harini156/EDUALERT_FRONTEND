package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentResources : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: StudentResourceAdapter
    private lateinit var resourceList: ArrayList<StudentResourceModel>
    private var userRole: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Get the userRole if passed
        userRole = arguments?.getString(ARG_USER_ROLE)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_student_resources, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewResources)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Sample resource list (you can later fetch from server based on userRole)
        resourceList = arrayListOf(
            StudentResourceModel(
                "AI Basics PDF",
                "https://example.com/ai_basics.pdf",
                "Introduction to AI"
            ),
            StudentResourceModel(
                "Project Guidelines",
                "https://example.com/guidelines.docx",
                "Instructions for final project"
            ),
            StudentResourceModel(
                "Machine Learning Notes",
                "https://example.com/ml_notes.pdf",
                "Detailed ML concepts"
            )
        )

        adapter = StudentResourceAdapter(resourceList)
        recyclerView.adapter = adapter

        return view
    }

    companion object {
        private const val ARG_USER_ROLE = "userRole"

        fun newInstance(userRole: String): StudentResourcesFragment {
            val fragment = StudentResourcesFragment()
            val bundle = Bundle()
            bundle.putString(ARG_USER_ROLE, userRole)
            fragment.arguments = bundle
            return fragment
        }
    }

}

