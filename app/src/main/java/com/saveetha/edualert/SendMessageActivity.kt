package com.saveetha.edualert

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class SendMessageActivity : AppCompatActivity() {

    private lateinit var btnDept: MaterialButton
    private lateinit var btnYear: MaterialButton
    private lateinit var btnDeptYear: MaterialButton
    private lateinit var containerInputs: LinearLayout
    private lateinit var etTitle: TextInputEditText
    private lateinit var etMessage: TextInputEditText
    private lateinit var btnAttachFile: MaterialButton
    private lateinit var tvFileName: TextView
    private lateinit var btnSend: MaterialButton
    private lateinit var bottomNavigationView: BottomNavigationView

    private var attachedFileUri: Uri? = null

    // Dynamic refs for dept/year inputs
    private var deptEditText: TextInputEditText? = null
    private var yearEditText: TextInputEditText? = null

    companion object {
        private const val FILE_PICKER_REQUEST = 101
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_send_message)

        // Initialize views
        btnDept = findViewById(R.id.btnDept)
        btnYear = findViewById(R.id.btnYear)
        btnDeptYear = findViewById(R.id.btnDeptYear)
        containerInputs = findViewById(R.id.containerInputs)
        etTitle = findViewById(R.id.etTitle)
        etMessage = findViewById(R.id.etMessage)
        btnAttachFile = findViewById(R.id.btnAttachFile)
        tvFileName = findViewById(R.id.tvFileName)
        btnSend = findViewById(R.id.btnSend)
        bottomNavigationView = findViewById(R.id.bottomNavigationView)

        // Button click handlers for dynamic input fields
        btnDept.setOnClickListener { showDeptField() }
        btnYear.setOnClickListener { showYearField() }
        btnDeptYear.setOnClickListener { showDeptYearFields() }

        // File picker
        btnAttachFile.setOnClickListener { openFilePicker() }

        // Send button
        btnSend.setOnClickListener { sendMessage() }

        // Bottom Navigation
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.staff_nav_home -> { Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show(); true }
                R.id.staff_nav_sent -> { Toast.makeText(this, "Sent Messages", Toast.LENGTH_SHORT).show(); true }
                R.id.staff_nav_settings -> { Toast.makeText(this, "Settings Clicked", Toast.LENGTH_SHORT).show(); true }
                else -> false
            }
        }
    }

    // Show Dept input field
    private fun showDeptField() {
        containerInputs.removeAllViews()
        deptEditText = TextInputEditText(this)
        val deptInputLayout = TextInputLayout(this).apply {
            hint = "Enter Department"
            addView(deptEditText)
        }
        containerInputs.addView(deptInputLayout)
        yearEditText = null
    }

    // Show Year input field
    private fun showYearField() {
        containerInputs.removeAllViews()
        yearEditText = TextInputEditText(this)
        val yearInputLayout = TextInputLayout(this).apply {
            hint = "Enter Year"
            addView(yearEditText)
        }
        containerInputs.addView(yearInputLayout)
        deptEditText = null
    }

    // Show both Dept + Year input fields
    private fun showDeptYearFields() {
        containerInputs.removeAllViews()

        deptEditText = TextInputEditText(this)
        val deptInputLayout = TextInputLayout(this).apply {
            hint = "Enter Department"
            addView(deptEditText)
        }

        yearEditText = TextInputEditText(this)
        val yearInputLayout = TextInputLayout(this).apply {
            hint = "Enter Year"
            addView(yearEditText)
        }

        containerInputs.addView(deptInputLayout)
        containerInputs.addView(yearInputLayout)
    }

    // Open File Picker
    private fun openFilePicker() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply { type = "*/*" }
        startActivityForResult(intent, FILE_PICKER_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == FILE_PICKER_REQUEST && resultCode == Activity.RESULT_OK) {
            data?.data?.let {
                attachedFileUri = it
                tvFileName.text = it.lastPathSegment ?: "File Selected"
            }
        }
    }

    // Send Message
    private fun sendMessage() {
        val title = etTitle.text.toString().trim()
        val message = etMessage.text.toString().trim()

        if (title.isEmpty() || message.isEmpty()) {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            return
        }

        val deptInput = deptEditText?.text?.toString()
        val yearInput = yearEditText?.text?.toString()

        Toast.makeText(this,
            "Message Sent!\nTitle: $title\nMessage: $message\nDept: $deptInput\nYear: $yearInput\nFile: ${attachedFileUri?.lastPathSegment ?: "No File"}",
            Toast.LENGTH_LONG).show()
    }
}
