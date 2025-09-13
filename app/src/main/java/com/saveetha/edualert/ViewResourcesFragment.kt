package com.saveetha.edualert

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class StudentResourcesFragment : Fragment() {

    private lateinit var rvResources: RecyclerView
    private lateinit var adapter: ResourceAdapter
    private val resources = mutableListOf<Resource>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_view_resources, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        rvResources = view.findViewById(R.id.rvResources)

        // TODO: Replace this with API/DB fetch
        resources.addAll(
            listOf(
                Resource(title = "Unit 1 Notes", desc = "PDF", fileName = "unit1.pdf", fileUrl = "https://example.com/unit1.pdf"),
                Resource(title = "Lab Manual", desc = "DOCX", fileName = "lab_manual.docx", fileUrl = "https://example.com/lab_manual.docx")
            )
        )

        adapter = ResourceAdapter(
            items = resources,
            isStaff = false,
            onDeleteClick = null,
            onOpenClick = { resource -> openResource(resource) }
        )
        rvResources.layoutManager = LinearLayoutManager(requireContext())
        rvResources.adapter = adapter
    }

    private fun openResource(resource: Resource) {
        val uri = Uri.parse(resource.fileUrl)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = uri
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        try {
            startActivity(Intent.createChooser(intent, "Open with"))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(requireContext(), "No app to open this file", Toast.LENGTH_SHORT).show()
        }
    }
}
