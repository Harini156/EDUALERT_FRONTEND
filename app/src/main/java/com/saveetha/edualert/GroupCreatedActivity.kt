package com.saveetha.edualert

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class GroupCreatedActivity : AppCompatActivity() {

    private lateinit var tvGroupCode: TextView
    private lateinit var tvGroupCodeLabel: TextView
    private lateinit var btnCopyCode: Button
    private lateinit var btnShareCode: Button
    private lateinit var btnGoToDashboard: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_group_created)

        val groupType = intent.getStringExtra("groupType") ?: "PRIVATE"
        val groupCode = intent.getStringExtra("groupCode") ?: "N/A"
        val groupName = intent.getStringExtra("groupName") ?: "Unnamed Group"

        tvGroupCode = findViewById(R.id.tvGroupCode)
        tvGroupCodeLabel = findViewById(R.id.tvGroupCodeLabel)
        btnCopyCode = findViewById(R.id.btnCopyCode)
        btnShareCode = findViewById(R.id.btnShareCode)
        btnGoToDashboard = findViewById(R.id.btnGoToDashboard)

        if (groupType == "PRIVATE") {
            // Show group code and related buttons
            tvGroupCode.text = groupCode
            tvGroupCode.visibility = View.VISIBLE
            tvGroupCodeLabel.visibility = View.VISIBLE
            btnCopyCode.visibility = View.VISIBLE
            btnShareCode.visibility = View.VISIBLE
        } else {
            // Public group → hide code views
            tvGroupCode.visibility = View.GONE
            tvGroupCodeLabel.visibility = View.GONE
            btnCopyCode.visibility = View.GONE
            btnShareCode.visibility = View.GONE
        }

        // Copy Code to Clipboard (only works for private)
        btnCopyCode.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Group Code", tvGroupCode.text.toString())
            clipboard.setPrimaryClip(clip)
            Toast.makeText(this, "Group code copied to clipboard", Toast.LENGTH_SHORT).show()
        }

        // Share Code via Intent (only works for private)
        btnShareCode.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "Private Group Code")
                putExtra(Intent.EXTRA_TEXT, "Join my private group using this code: ${tvGroupCode.text}")
            }
            startActivity(Intent.createChooser(shareIntent, "Share group code via"))
        }

        // Go to GroupDetailsActivity
        btnGoToDashboard.setOnClickListener {
            val intent = Intent(this, GroupDetailsActivity::class.java)
            intent.putExtra("groupName", groupName)
            intent.putExtra("groupType", groupType)
            if (groupType == "PRIVATE") {
                intent.putExtra("groupCode", groupCode)
            }
            startActivity(intent)
            finish()
        }
    }
}
