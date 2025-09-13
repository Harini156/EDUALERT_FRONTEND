package com.saveetha.edualert

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.tabs.TabLayout
import com.google.android.material.button.MaterialButton
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class Login : AppCompatActivity() {

    private var isPasswordVisible = false
    private var selectedRole = "Student"  // default role

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val tabLayout = findViewById<TabLayout>(R.id.roleTabLayout)
        val roleIcon = findViewById<ImageView>(R.id.roleIcon)
        val emailField = findViewById<EditText>(R.id.emailField)
        val passwordField = findViewById<EditText>(R.id.passwordField)
        val togglePassword = findViewById<ImageView>(R.id.togglePassword)
        val signupText = findViewById<TextView>(R.id.signUpLink)
        val loginButton = findViewById<MaterialButton>(R.id.loginButton)
        val forgotPassword = findViewById<TextView>(R.id.forgotPassword)

        if (intent.getBooleanExtra("LOGOUT_MSG", false)) {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
        }

        tabLayout.addTab(tabLayout.newTab().setText("Student"))
        tabLayout.addTab(tabLayout.newTab().setText("Staff"))
        tabLayout.addTab(tabLayout.newTab().setText("Admin"))

        roleIcon.setImageResource(R.drawable.stuframe)

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                selectedRole = tab.text.toString()
                when (tab.position) {
                    0 -> roleIcon.setImageResource(R.drawable.stuframe)
                    1 -> roleIcon.setImageResource(R.drawable.stafframe)
                    2 -> roleIcon.setImageResource(R.drawable.adminframe)
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        togglePassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            passwordField.inputType = if (isPasswordVisible)
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            else
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            passwordField.setSelection(passwordField.text.length)
        }

        signupText.setOnClickListener {
            startActivity(Intent(this, CreateAccount::class.java))
        }

        forgotPassword.setOnClickListener {
            startActivity(Intent(this, ResetPasswordActivity::class.java))
        }

        loginButton.setOnClickListener {
            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString().trim()
            val role = selectedRole.lowercase()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter both Email and Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val progressDialog = ProgressDialog(this)
            progressDialog.setMessage("Logging in...")
            progressDialog.setCancelable(false)
            progressDialog.show()
            loginButton.isEnabled = false

            val url = "https://7nthnfkb-80.inc1.devtunnels.ms/edualert/api/login.php"
            val requestQueue = Volley.newRequestQueue(this)

            val stringRequest = object : StringRequest(
                Request.Method.POST, url,
                { response ->
                    progressDialog.dismiss()
                    loginButton.isEnabled = true
                    try {
                        val json = JSONObject(response)
                        val status = json.getString("status")
                        if (status == "success") {
                            val user = json.getJSONObject("user")
                            val userType = user.getString("user_type").lowercase()
                            val userId = user.getString("user_id")

                            val sharedPref = getSharedPreferences("EduAlertPrefs", MODE_PRIVATE)
                            with(sharedPref.edit()) {
                                putString("USER_ID", userId)
                                putString("EMAIL", user.getString("email"))
                                putString("NAME", user.getString("name"))
                                apply()
                            }

                            when (userType) {
                                "admin" -> {
                                    startActivity(Intent(this, AdminNavActivity::class.java))
                                    finish()
                                }
                                "staff" -> {
                                    // 🔹 Fetch staff details before navigation
                                    fetchStaffDetails(userId, progressDialog)
                                }
                                else -> {
                                    Toast.makeText(this, "Unknown user type", Toast.LENGTH_SHORT).show()
                                }
                            }
                        } else {
                            val message = json.getString("message")
                            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                        Toast.makeText(this, "Error parsing response", Toast.LENGTH_SHORT).show()
                    }
                },
                { error ->
                    progressDialog.dismiss()
                    loginButton.isEnabled = true
                    error.printStackTrace()
                    Toast.makeText(this, "Network error: ${error.message}", Toast.LENGTH_SHORT).show()
                }
            ) {
                override fun getParams(): MutableMap<String, String> {
                    return mutableMapOf(
                        "email" to email,
                        "password" to password,
                        "role" to role
                    )
                }
            }

            requestQueue.add(stringRequest)
        }
    }

    private fun fetchStaffDetails(userId: String, progressDialog: ProgressDialog) {
        progressDialog.setMessage("Fetching staff details...")

        val apiService = ApiClient.instance

        apiService.getStaffDetails(userId).enqueue(object : Callback<StaffDetailsResponse> {
            override fun onResponse(
                call: Call<StaffDetailsResponse>,
                response: Response<StaffDetailsResponse>
            ) {
                progressDialog.dismiss()
                if (response.isSuccessful && response.body() != null) {
                    val staff = response.body()!!.data   // ✅ nested object

                    if (staff != null) {
                        val designation = staff.designation?.lowercase() ?: ""
                        val staffType = staff.staff_type.lowercase()

                        val intent = Intent(this@Login, StaffNavActivity::class.java)
                        intent.putExtra("designation", designation)
                        intent.putExtra("staff_type", staffType)
                        startActivity(intent)
                        finish()
                    } else {
                        Toast.makeText(this@Login, "No staff data found", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@Login, "Failed to fetch staff details", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<StaffDetailsResponse>, t: Throwable) {
                progressDialog.dismiss()
                Toast.makeText(this@Login, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

}
