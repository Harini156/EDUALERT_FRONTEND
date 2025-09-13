// com/saveetha/edualert/adapters/ReceivedMessageAdapter.kt
package com.saveetha.edualert.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.saveetha.edualert.R
import com.saveetha.edualert.models.Receivedmsg

class ReceivedMessageAdapter(
    private val context: Context,
    private val messages: List<Receivedmsg>,
    private val userType: String // "Student" or "Staff"
) : RecyclerView.Adapter<ReceivedMessageAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        val tvDepartment: TextView = itemView.findViewById(R.id.tvDepartment)
        val tvYearOrDesignation: TextView = itemView.findViewById(R.id.tvYearOrDesignation)
        val tvAttachment: TextView = itemView.findViewById(R.id.tvAttachment)
        val tvCreatedAt: TextView = itemView.findViewById(R.id.tvCreatedAt)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_received_message, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val msg = messages[position]

        holder.tvTitle.text = msg.title
        holder.tvContent.text = msg.content
        holder.tvDepartment.text = "Department: ${msg.department ?: "-"}"
        holder.tvAttachment.text = "Attachment: ${msg.attachment ?: "-"}"
        holder.tvCreatedAt.text = "Created At: ${msg.created_at}"

        if (userType.equals("Student", ignoreCase = true)) {
            holder.tvYearOrDesignation.text = "Year: ${msg.year ?: "-"}"
        } else {
            holder.tvYearOrDesignation.text = "Designation: ${msg.designation ?: "-"}"
        }
    }

    override fun getItemCount(): Int = messages.size
}
