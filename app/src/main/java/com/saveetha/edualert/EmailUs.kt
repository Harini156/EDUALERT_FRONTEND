package com.saveetha.edualert
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class EmailUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_email_us)

        val nameField = findViewById<EditText>(R.id.nameInput)
        val emailField = findViewById<EditText>(R.id.emailInput)
        val messageField = findViewById<EditText>(R.id.messageInput)
        val sendButton = findViewById<Button>(R.id.sendButton)

        // Back button action

        // Send Email button action
        sendButton.setOnClickListener {
            val userName = nameField.text.toString()
            val userEmail = emailField.text.toString()
            val userMessage = messageField.text.toString()

            val subject = "Support Request from $userName"
            val body = "Email: $userEmail\n\nMessage:\n$userMessage"

            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:support@edualertapp.com")  // Your support email
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, body)
            }

            startActivity(Intent.createChooser(intent, "Send Email Using"))
        }
    }
}
