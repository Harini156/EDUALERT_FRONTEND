package com.saveetha.edualert.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.saveetha.edualert.R
import com.saveetha.edualert.models.AdminMessage

class AdminMessageAdapter(
    private val context: Context,
    private val messages: List<AdminMessage>
) : RecyclerView.Adapter<AdminMessageAdapter.MessageViewHolder>() {

    inner class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvDescription)
        val tvAttachment: TextView = itemView.findViewById(R.id.tvAttachment)
        val tvRecipientType: TextView = itemView.findViewById(R.id.tvRecipientType)
        val tvDepartment: TextView = itemView.findViewById(R.id.tvDepartment)
        val tvStaffType: TextView = itemView.findViewById(R.id.tvStaffType)
        val tvDesignation: TextView = itemView.findViewById(R.id.tvDesignation)
        val tvYear: TextView = itemView.findViewById(R.id.tvYear)
        val tvStayType: TextView = itemView.findViewById(R.id.tvStayType)
        val tvGender: TextView = itemView.findViewById(R.id.tvGender)
        val tvCgpa: TextView = itemView.findViewById(R.id.tvCgpa)
        val tvBacklogs: TextView = itemView.findViewById(R.id.tvBacklogs)
        val tvCreatedAt: TextView = itemView.findViewById(R.id.tvCreatedAt)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }

    override fun getItemCount(): Int = messages.size

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val msg = messages[position]

        holder.tvTitle.text = msg.title
        holder.tvContent.text = msg.content
        holder.tvAttachment.text = msg.attachment ?: "No Attachment"
        holder.tvCreatedAt.text = msg.createdAt

        // Recipient type logic
        holder.tvRecipientType.text = "Recipient: ${msg.recipientType ?: "-"}"

        // Show/hide fields based on type
        if (msg.recipientType.equals("students", true)) {
            holder.tvYear.visibility = View.VISIBLE
            holder.tvDepartment.visibility = View.VISIBLE
            holder.tvCgpa.visibility = View.VISIBLE
            holder.tvBacklogs.visibility = View.VISIBLE
            holder.tvStayType.visibility = View.VISIBLE
            holder.tvGender.visibility = View.VISIBLE

            holder.tvStaffType.visibility = View.GONE
            holder.tvDesignation.visibility = View.GONE
        } else if (msg.recipientType.equals("staff", true)) {
            holder.tvStaffType.visibility = View.VISIBLE
            holder.tvDesignation.visibility = View.VISIBLE
            holder.tvDepartment.visibility = View.VISIBLE

            holder.tvYear.visibility = View.GONE
            holder.tvCgpa.visibility = View.GONE
            holder.tvBacklogs.visibility = View.GONE
            holder.tvStayType.visibility = View.GONE
            holder.tvGender.visibility = View.GONE
        } else { // both
            // show minimal info
            holder.tvYear.visibility = View.GONE
            holder.tvCgpa.visibility = View.GONE
            holder.tvBacklogs.visibility = View.GONE
            holder.tvStayType.visibility = View.GONE
            holder.tvGender.visibility = View.GONE
            holder.tvStaffType.visibility = View.GONE
            holder.tvDesignation.visibility = View.GONE
            holder.tvDepartment.visibility = View.GONE
        }

        holder.tvDepartment.text = "Department: ${msg.department ?: "-"}"
        holder.tvStaffType.text = "Staff Type: ${msg.staffType ?: "-"}"
        holder.tvDesignation.text = "Designation: ${msg.designation ?: "-"}"
        holder.tvYear.text = "Year: ${msg.year ?: "-"}"
        holder.tvStayType.text = "Stay Type: ${msg.stayType ?: "-"}"
        holder.tvGender.text = "Gender: ${msg.gender ?: "-"}"
        holder.tvCgpa.text = "CGPA: ${msg.cgpa ?: "-"}"
        holder.tvBacklogs.text = "Backlogs: ${msg.backlogs ?: "-"}"
    }
}
