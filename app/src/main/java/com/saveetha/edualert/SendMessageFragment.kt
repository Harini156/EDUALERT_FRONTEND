package com.saveetha.edualert

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.widget.AppCompatButton
import androidx.fragment.app.Fragment
import okhttp3.*
import java.io.IOException

class SendMessageFragment : Fragment() {

    private var recipientType: String? = null
    private var attachmentUri: Uri? = null
    private val PICK_FILE_REQUEST = 1001

    // reference for file name display
    private var selectedFileName: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        recipientType = arguments?.getString(ARG_RECIPIENT) // student/staff/both
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_send_message, container, false)

        val toText = view.findViewById<TextView>(R.id.toText)
        val titleField = view.findViewById<EditText>(R.id.messageTitle)
        val messageField = view.findViewById<EditText>(R.id.messageContent)
        val sendBtn = view.findViewById<AppCompatButton>(R.id.sendMessageBtn)
        val attachmentLayout = view.findViewById<LinearLayout>(R.id.attachmentLayout)
        selectedFileName = view.findViewById(R.id.selectedFileName)

        // ✅ Show recipient type
        toText.text = when (recipientType) {
            "student" -> "To: Students"
            "staff" -> "To: Staff"
            "both" -> "To: All"
            else -> "To: Unknown"
        }

        // ✅ Handle attachment click
        attachmentLayout.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "*/*"
            }
            startActivityForResult(Intent.createChooser(intent, "Select Attachment"), PICK_FILE_REQUEST)
        }

        // ✅ Send button click
        sendBtn.setOnClickListener {
            val subject = titleField.text.toString().trim()
            val message = messageField.text.toString().trim()

            if (subject.isEmpty() || message.isEmpty()) {
                Toast.makeText(requireContext(), "Subject and message are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            sendMessageToServer(subject, message, attachmentUri)
        }

        return view
    }

    // ✅ Handle file picker result
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_FILE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            attachmentUri = data.data

            // ✅ Extract only the last part (filename)
            val fileName = attachmentUri?.lastPathSegment?.substringAfterLast("/") ?: "File selected"
            selectedFileName?.text = fileName
        }
    }

    private fun sendMessageToServer(subject: String, message: String, attachment: Uri?) {
        val client = OkHttpClient()
        val url = "https://7nthnfkb-80.inc1.devtunnels.ms/edualert/api/admindash.php"

        val builder = MultipartBody.Builder().setType(MultipartBody.FORM)
            // ✅ Add sender_id (for now hardcoded as "1", replace later with logged-in ID)
            .addFormDataPart("sender_id", "1")
            .addFormDataPart("recipient_type", recipientType ?: "")
            .addFormDataPart("subject", subject)
            .addFormDataPart("message", message)

        // ✅ Attachment is optional
        if (attachment != null) {
            try {
                val inputStream = requireContext().contentResolver.openInputStream(attachment)
                val fileName = attachment.lastPathSegment?.substringAfterLast("/") ?: "attachment"
                val fileBytes = inputStream?.readBytes()

                if (fileBytes != null) {
                    builder.addFormDataPart(
                        "attachment",
                        fileName,
                        RequestBody.create(MediaType.parse("application/octet-stream"), fileBytes)
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(requireContext(), "Failed to read attachment", Toast.LENGTH_SHORT).show()
            }
        }

        val request = Request.Builder()
            .url(url)
            .post(builder.build())
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                activity?.runOnUiThread {
                    Toast.makeText(requireContext(), "Failed: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body()?.string()
                activity?.runOnUiThread {
                    if (response.isSuccessful) {
                        Toast.makeText(requireContext(), body ?: "Message sent!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(requireContext(), "Error: $body", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        })
    }

    companion object {
        private const val ARG_RECIPIENT = "recipient_type"

        fun newInstance(recipient: String): SendMessageFragment {
            val fragment = SendMessageFragment()
            val args = Bundle()
            args.putString(ARG_RECIPIENT, recipient)
            fragment.arguments = args
            return fragment
        }
    }
}
