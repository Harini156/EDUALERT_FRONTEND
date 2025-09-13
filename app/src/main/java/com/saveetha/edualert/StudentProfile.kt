package com.saveetha.edualert


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class StudentProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_student_profile) // <-- use your XML filename

        // Bind views
        val nameText: TextView = findViewById(R.id.studentNameText)
        val courseText: TextView = findViewById(R.id.studentCourseText)
        val yearText: TextView = findViewById(R.id.studentYearText)
        val regNoText: TextView = findViewById(R.id.studentRegNoText)
        val emailText: TextView = findViewById(R.id.studentEmailText)
        val phoneText: TextView = findViewById(R.id.studentPhoneText)

        // Example values (you can fetch these from DB or API)
        val studentName = "Ananya Raj"
        val studentCourse = "B.E. CSE"
        val studentYear = "2nd Year"
        val studentRegNo = "22ECE1034"
        val studentEmail = "ananya.raj@college.edu"
        val studentPhone = "+91 9876543210"

        // Set values to UI
        nameText.text = studentName
        courseText.text = studentCourse
        yearText.text = studentYear
        regNoText.text = studentRegNo
        emailText.text = studentEmail
        phoneText.text = studentPhone
    }
}
