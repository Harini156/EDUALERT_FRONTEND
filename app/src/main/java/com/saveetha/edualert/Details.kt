package com.saveetha.edualert

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Details : AppCompatActivity() {

    private lateinit var studentFields: LinearLayout
    private lateinit var staffFields: LinearLayout
    private lateinit var continueButton: AppCompatButton
    private lateinit var staffDeptDesignationLayout: LinearLayout
    private lateinit var staffTypeField: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        studentFields = findViewById(R.id.studentExtraFields)
        staffFields = findViewById(R.id.staffExtraFields)
        continueButton = findViewById(R.id.continueButton)
        staffDeptDesignationLayout = findViewById(R.id.staffDeptDesignationLayout)
        staffTypeField = findViewById(R.id.staffTypeField)

        val userType = intent.getStringExtra("userType")?.lowercase()
        val userId = intent.getStringExtra("userId") ?: ""

        when (userType) {
            "student" -> {
                studentFields.visibility = LinearLayout.VISIBLE
                staffFields.visibility = LinearLayout.GONE
            }
            "staff" -> {
                staffFields.visibility = LinearLayout.VISIBLE
                studentFields.visibility = LinearLayout.GONE
            }
            else -> {
                startActivity(Intent(this, Login::class.java))
                finish()
            }
        }

        // Use TextWatcher for real-time staff type input
        staffTypeField.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val staffType = s.toString().lowercase().replace("-", " ").replace("_", " ").trim()
                staffDeptDesignationLayout.visibility =
                    if (staffType == "teaching") LinearLayout.VISIBLE else LinearLayout.GONE
            }
        })

        continueButton.setOnClickListener {
            if (userType == "student") saveStudentDetails(userId)
            else if (userType == "staff") saveStaffDetails(userId)
        }
    }

    private fun saveStudentDetails(userId: String) {
        val dob = findViewById<EditText>(R.id.dobField).text.toString()
        val gender = findViewById<EditText>(R.id.genderField).text.toString()
        val bloodGroup = findViewById<EditText>(R.id.bloodGroupField).text.toString()
        val department = findViewById<EditText>(R.id.departmentFieldStudent).text.toString()
        val year = findViewById<EditText>(R.id.yearField).text.toString()
        val cgpa = findViewById<EditText>(R.id.cgpaField).text.toString()
        val backlogs = findViewById<EditText>(R.id.backlogsField).text.toString()
        val stayType = findViewById<EditText>(R.id.stayTypeField).text.toString()
        val phone = findViewById<EditText>(R.id.phoneField).text.toString()
        val address = findViewById<EditText>(R.id.addressField).text.toString()

        ApiClient.instance.saveStudentDetails(
            userId, dob, gender, bloodGroup, department, year, cgpa,
            backlogs, stayType, phone, address
        ).enqueue(studentCallback)
    }

    private fun saveStaffDetails(userId: String) {
        val dob = findViewById<EditText>(R.id.dobFieldStaff).text.toString()
        val staffType = staffTypeField.text.toString().lowercase().replace("-", " ").replace("_", " ").trim()
        val phone = findViewById<EditText>(R.id.phoneField).text.toString()
        val address = findViewById<EditText>(R.id.addressField).text.toString()

        val department: String?
        val designation: String?
        if (staffType == "teaching") {
            department = findViewById<EditText>(R.id.departmentFieldStaff).text.toString()
            designation = findViewById<EditText>(R.id.designationField).text.toString()
        } else {
            department = null
            designation = null
        }

        ApiClient.instance.saveStaffDetails(userId, dob, staffType, department, designation, phone, address)
            .enqueue(staffCallback)
    }

    private val studentCallback = object : Callback<GenericResponse> {
        override fun onResponse(call: Call<GenericResponse>, response: Response<GenericResponse>) {
            if (response.isSuccessful && response.body()?.status == "success") {
                Toast.makeText(this@Details, "Student details saved", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@Details, Login::class.java))
                finish()
            } else {
                Toast.makeText(this@Details, "Error: ${response.body()?.message}", Toast.LENGTH_SHORT).show()
            }
        }

        override fun onFailure(call: Call<GenericResponse>, t: Throwable) {
            Toast.makeText(this@Details, "Failed: ${t.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private val staffCallback = object : Callback<GenericResponse> {
        override fun onResponse(call: Call<GenericResponse>, response: Response<GenericResponse>) {
            if (response.isSuccessful && response.body()?.status == "success") {
                Toast.makeText(this@Details, "Staff details saved", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this@Details, Login::class.java))
                finish()
            } else {
                Toast.makeText(this@Details, "Error: ${response.body()?.message}", Toast.LENGTH_SHORT).show()
            }
        }

        override fun onFailure(call: Call<GenericResponse>, t: Throwable) {
            Toast.makeText(this@Details, "Failed: ${t.message}", Toast.LENGTH_SHORT).show()
        }
    }
}
