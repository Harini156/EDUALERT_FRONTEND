package com.saveetha.edualert

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ManageResourcesFragment : Fragment() {

    private lateinit var etTitle: EditText
    private lateinit var etDesc: EditText
    private lateinit var btnChoose: Button
    private lateinit var tvFileName: TextView
    private lateinit var btnUpload: Button
    private lateinit var rvResources: RecyclerView
    private lateinit var adapter: ResourceAdapter

    private var selectedFileUri: Uri? = null
    private val resources = mutableListOf<Resource>()

    // argument to receive userRole
    private var userRole: String? = null

    private val pickFile = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedFileUri = uri
        tvFileName.text = uri?.lastPathSegment ?: "No file selected"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // get argument passed from activity
        userRole = arguments?.getString(ARG_USER_ROLE)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_manage_resources, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etTitle = view.findViewById(R.id.etResourceTitle)
        etDesc = view.findViewById(R.id.etResourceDesc)
        btnChoose = view.findViewById(R.id.btnChooseFile)
        tvFileName = view.findViewById(R.id.tvFileName)
        btnUpload = view.findViewById(R.id.btnUpload)
        rvResources = view.findViewById(R.id.rvResources)

        adapter = ResourceAdapter(
            items = resources,
            isStaff = (userRole == "staff"), // use userRole here
            onDeleteClick = { _, position ->
                adapter.removeAt(position)
                Toast.makeText(requireContext(), "Resource deleted", Toast.LENGTH_SHORT).show()
            },
            onOpenClick = { resource ->
                openResource(resource)
            }
        )

        rvResources.layoutManager = LinearLayoutManager(requireContext())
        rvResources.adapter = adapter

        btnChoose.setOnClickListener { pickFile.launch("*/*") }

        btnUpload.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDesc.text.toString().trim()
            val uri = selectedFileUri

            if (title.isEmpty()) {
                Toast.makeText(requireContext(), "Enter title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (uri == null) {
                Toast.makeText(requireContext(), "Choose a file", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fileName = uri.lastPathSegment ?: "file"
            val newResource = Resource(
                title = title,
                desc = desc,
                fileName = fileName,
                fileUrl = uri.toString()
            )

            adapter.add(newResource)
            etTitle.text.clear()
            etDesc.text.clear()
            tvFileName.text = "No file selected"
            selectedFileUri = null

            Toast.makeText(requireContext(), "Uploaded", Toast.LENGTH_SHORT).show()
            // TODO: also upload to backend/storage here
        }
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

    companion object {
        private const val ARG_USER_ROLE = "userRole"

        fun newInstance(userRole: String): ManageResourcesFragment {
            val fragment = ManageResourcesFragment()
            val args = Bundle()
            args.putString(ARG_USER_ROLE, userRole)
            fragment.arguments = args
            return fragment
        }
    }
}
