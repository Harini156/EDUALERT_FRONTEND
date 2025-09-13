package com.saveetha.edualert

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class SubmitTaskFragment : Fragment() {

    private lateinit var etAnswer: EditText
    private lateinit var btnChooseFile: Button
    private lateinit var tvFileChosen: TextView
    private lateinit var btnSubmit: Button
    private lateinit var btnClear: Button

    private var selectedFileUri: Uri? = null
    private var taskId: String = "1"  // in real app → pass via arguments/intent
    private var studentId: String = "S101"
    private var studentName: String = "John Doe"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_submit_task, container, false)

        etAnswer = view.findViewById(R.id.etAnswer)
        btnChooseFile = view.findViewById(R.id.btnChooseFile)
        tvFileChosen = view.findViewById(R.id.tvFileChosen)
        btnSubmit = view.findViewById(R.id.btnSubmitTask)
        btnClear = view.findViewById(R.id.btnClearSubmission)

        // Choose file
        btnChooseFile.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "*/*"
            startActivityForResult(intent, 100)
        }

        // Submit
        btnSubmit.setOnClickListener {
            submitTask()
        }

        // Clear fields
        btnClear.setOnClickListener {
            clearFields()
        }

        return view
    }

    private fun submitTask() {
        val answer = etAnswer.text.toString().trim()

        if (answer.isEmpty() && selectedFileUri == null) {
            Toast.makeText(requireContext(), "Enter answer or attach a file", Toast.LENGTH_SHORT).show()
            return
        }

        // TODO: send data to PHP backend (Retrofit/Volley/OkHttp)
        // Parameters: task_id, student_id, student_name, submission_text, file

        Toast.makeText(requireContext(), "Task Submitted Successfully ✅", Toast.LENGTH_LONG).show()
        clearFields()
    }

    private fun clearFields() {
        etAnswer.text.clear()
        tvFileChosen.text = "No file chosen"
        selectedFileUri = null
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            selectedFileUri = data?.data
            tvFileChosen.text = selectedFileUri?.lastPathSegment ?: "File Selected"
        }
    }
}
