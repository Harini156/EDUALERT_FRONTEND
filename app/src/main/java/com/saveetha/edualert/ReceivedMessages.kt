// com/saveetha/edualert/ReceivedMessagesFragment.kt
package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.saveetha.edualert.adapters.ReceivedMessageAdapter
import com.saveetha.edualert.models.Receivedmsg
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ReceivedMessagesFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: ReceivedMessageAdapter
    private val messageList = mutableListOf<Receivedmsg>()
    private var userType = "Student" // default
    private var department: String? = null
    private var year: String? = null
    private var designation: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_received_messages, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewMessages)
        progressBar = view.findViewById(R.id.progressBar)
        recyclerView.layoutManager = LinearLayoutManager(context)

        // ✅ get args from login/session
        arguments?.let {
            userType = it.getString("user_type", "Student")
            department = it.getString("department")
            year = it.getString("year")
            designation = it.getString("designation")
        }

        adapter = ReceivedMessageAdapter(requireContext(), messageList, userType)
        recyclerView.adapter = adapter

        fetchMessages()
        return view
    }

    private fun fetchMessages() {
        progressBar.visibility = View.VISIBLE
        recyclerView.visibility = View.GONE

        ApiClient.instance.getReceivedMessages(userType, department, year, designation)
            .enqueue(object : Callback<List<Receivedmsg>> {
                override fun onResponse(
                    call: Call<List<Receivedmsg>>,
                    response: Response<List<Receivedmsg>>
                ) {
                    progressBar.visibility = View.GONE
                    if (response.isSuccessful && response.body() != null) {
                        messageList.clear()
                        messageList.addAll(response.body()!!)
                        recyclerView.visibility = View.VISIBLE
                        adapter.notifyDataSetChanged()
                    }
                }

                override fun onFailure(call: Call<List<Receivedmsg>>, t: Throwable) {
                    progressBar.visibility = View.GONE
                }
            })
    }
}
