package com.saveetha.edualert


import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.style.StyleSpan
import android.text.style.StrikethroughSpan
import android.text.style.UnderlineSpan
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Typeface
import androidx.activity.result.contract.ActivityResultContracts

class AnnouncementActivity : AppCompatActivity() {

    private lateinit var editText: EditText
    private lateinit var boldBtn: ImageButton
    private lateinit var italicBtn: ImageButton
    private lateinit var underlineBtn: ImageButton
    private lateinit var strikeBtn: ImageButton
    private lateinit var uploadBtn: ImageButton
    private lateinit var postBtn: Button
    private lateinit var cancelBtn: Button

    private val filePicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            Toast.makeText(this, "File Selected: $uri", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_announcement)

        editText = findViewById(R.id.editText)
        boldBtn = findViewById(R.id.boldBtn)
        italicBtn = findViewById(R.id.italicBtn)
        underlineBtn = findViewById(R.id.underlineBtn)
        strikeBtn = findViewById(R.id.strikeBtn)
        uploadBtn = findViewById(R.id.uploadBtn)
        postBtn = findViewById(R.id.postBtn)
        cancelBtn = findViewById(R.id.cancelBtn)

        boldBtn.setOnClickListener { applyStyle(Typeface.BOLD) }
        italicBtn.setOnClickListener { applyStyle(Typeface.ITALIC) }
        underlineBtn.setOnClickListener { applyUnderline() }
        strikeBtn.setOnClickListener { applyStrike() }

        uploadBtn.setOnClickListener {
            filePicker.launch("*/*")
        }

        postBtn.setOnClickListener {
            val text = editText.text.toString()
            Toast.makeText(this, "Announcement Posted:\n$text", Toast.LENGTH_SHORT).show()
        }

        cancelBtn.setOnClickListener {
            editText.text.clear()
        }
    }

    private fun applyStyle(style: Int) {
        val start = editText.selectionStart
        val end = editText.selectionEnd
        if (start < end) {
            val spannable = SpannableStringBuilder(editText.text)
            spannable.setSpan(StyleSpan(style), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            editText.text = spannable
        }
    }

    private fun applyUnderline() {
        val start = editText.selectionStart
        val end = editText.selectionEnd
        if (start < end) {
            val spannable = SpannableStringBuilder(editText.text)
            spannable.setSpan(UnderlineSpan(), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            editText.text = spannable
        }
    }

    private fun applyStrike() {
        val start = editText.selectionStart
        val end = editText.selectionEnd
        if (start < end) {
            val spannable = SpannableStringBuilder(editText.text)
            spannable.setSpan(StrikethroughSpan(), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            editText.text = spannable
        }
    }
}
