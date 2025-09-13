package com.saveetha.edualert.fragments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.saveetha.edualert.R
import com.saveetha.edualert.adapters.AdminMessageAdapter
import com.saveetha.edualert.models.AdminMessage
import org.json.JSONObject

class AdminMessagesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var emptyText: TextView
    private lateinit var adapter: AdminMessageAdapter
    private val messages = ArrayList<AdminMessage>()

    // Backend URL
    private val url = "https://7nthnfkb-80.inc1.devtunnels.ms/edualert/api/getadminmsg.php"

    private var userType: String = "students" // default
    private var designation: String? = null   // for staff only

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_admin_messages, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewAdminMessages)
        progressBar = view.findViewById(R.id.progressBar)
        emptyText = view.findViewById(R.id.emptyText)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = AdminMessageAdapter(requireContext(), messages)
        recyclerView.adapter = adapter

        // Get logged-in user info
        val sharedPref = requireContext().getSharedPreferences("EduAlertPrefs", Context.MODE_PRIVATE)
        userType = sharedPref.getString("USER_TYPE", "students") ?: "students"
        if (userType == "staff") {
            designation = sharedPref.getString("DESIGNATION", null)
        }

        fetchMessages()

        return view
    }

    private fun fetchMessages() {
        progressBar.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE
        emptyText.visibility = View.GONE

        val params = HashMap<String, String>()
        params["usertype"] = userType
        designation?.let { params["designation"] = it }

        val jsonObject = JSONObject(params as Map<*, *>)

        val queue: RequestQueue = Volley.newRequestQueue(requireContext())
        val request = JsonObjectRequest(
            Request.Method.POST, url, jsonObject,
            { response ->
                messages.clear()
                val jsonMessages = response.getJSONArray("messages")
                for (i in 0 until jsonMessages.length()) {
                    val obj = jsonMessages.getJSONObject(i)
                    messages.add(
                        AdminMessage(
                            id = obj.getString("id"),
                            title = obj.getString("title"),
                            content = obj.getString("content"),
                            attachment = obj.optString("attachment", null),
                            recipientType = obj.optString("recipient_type", null),
                            department = obj.optString("department", null),
                            staffType = obj.optString("staff_type", null),
                            designation = obj.optString("designation", null),
                            year = obj.optString("year", null),
                            stayType = obj.optString("stay_type", null),
                            gender = obj.optString("gender", null),
                            cgpa = obj.optString("cgpa", null),
                            backlogs = obj.optString("backlogs", null),
                            createdAt = obj.getString("created_at")
                        )
                    )
                }

                adapter.notifyDataSetChanged()
                progressBar.visibility = View.GONE

                if (messages.isEmpty()) {
                    emptyText.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                } else {
                    emptyText.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                }
            },
            { error ->
                progressBar.visibility = View.GONE
                recyclerView.visibility = View.GONE
                emptyText.visibility = View.VISIBLE
                emptyText.text = "Failed to load messages. Please try again."
                error.printStackTrace()
            }
        )

        queue.add(request)
    }
}
