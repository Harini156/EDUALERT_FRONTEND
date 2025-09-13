package com.saveetha.edualert

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CreateGroupActivity : AppCompatActivity() {

    private lateinit var groupNameEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var publicRadioButton: RadioButton
    private lateinit var privateRadioButton: RadioButton
    private lateinit var groupIdLayout: LinearLayout
    private lateinit var groupIdTextView: TextView
    private lateinit var createGroupButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_group)

        // Initialize views
        groupNameEditText = findViewById(R.id.groupNameEditText)
        descriptionEditText = findViewById(R.id.groupDescriptionEditText)
        radioGroup = findViewById(R.id.groupTypeRadioGroup)
        publicRadioButton = findViewById(R.id.publicRadioButton)
        privateRadioButton = findViewById(R.id.privateRadioButton)
        groupIdLayout = findViewById(R.id.groupIdLayout)
        groupIdTextView = findViewById(R.id.groupIdTextView)
        createGroupButton = findViewById(R.id.createGroupButton)

        // Show/hide group code for private groups
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.privateRadioButton) {
                val groupCode = generateGroupCode()
                groupIdTextView.text = groupCode
                groupIdLayout.visibility = View.VISIBLE
            } else {
                groupIdLayout.visibility = View.GONE
            }
        }

        // Handle Create Group button click
        createGroupButton.setOnClickListener {
            val groupName = groupNameEditText.text.toString()
            val description = descriptionEditText.text.toString()
            val visibility = when {
                publicRadioButton.isChecked -> "public"
                privateRadioButton.isChecked -> "private"
                else -> ""
            }

            if (groupName.isEmpty() || description.isEmpty() || visibility.isEmpty()) {
                Toast.makeText(this, "Please fill all fields and select visibility", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val generatedCode = if (visibility == "private") generateGroupCode() else "public"

            // Navigate to code screen if private
            if (visibility == "private") {
                val intent = Intent(this, GroupCreatedActivity::class.java)
                intent.putExtra("groupCode", generatedCode)
                intent.putExtra("groupName", groupName)
                startActivity(intent)
            }
        }
    }

    private fun generateGroupCode(): String {
        return "GRP2025_" + (100..999).random()
    }
}
