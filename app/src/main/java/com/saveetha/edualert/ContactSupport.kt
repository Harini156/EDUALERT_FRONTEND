package com.saveetha.edualert

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContactSupport : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact_support)  // Your XML layout

        // Get UI elements
        val callButton = findViewById<Button>(R.id.callButton)
        val emailText = findViewById<TextView>(R.id.emailText)

        // Open phone dialer when Call Now is clicked
        callButton.setOnClickListener {
            val phoneIntent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+919876543210") // Change to your support number
            }
            startActivity(phoneIntent)
        }

        // Open email app when Email text is clicked
        emailText.setOnClickListener {
            val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:support@edualertapp.com")
                putExtra(Intent.EXTRA_SUBJECT, "Support Request")
                putExtra(Intent.EXTRA_TEXT, "Hello, I need help with...")
            }
            startActivity(Intent.createChooser(emailIntent, "Send Email"))
        }
    }
}
