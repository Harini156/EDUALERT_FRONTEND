package com.saveetha.edualert.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.saveetha.edualert.R
import com.saveetha.edualert.Message

class MessageAdapter(
    private val context: Context,
    private val messages: MutableList<Message>
) : RecyclerView.Adapter<MessageAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvDescription)
        val tvRecipientType: TextView = itemView.findViewById(R.id.tvRecipientType)
        val tvDepartment: TextView = itemView.findViewById(R.id.tvDepartment)
        val tvYear: TextView = itemView.findViewById(R.id.tvYear)
        val tvDesignation: TextView = itemView.findViewById(R.id.tvDesignation)
        val tvAttachment: TextView = itemView.findViewById(R.id.tvAttachment)
        val tvCreatedAt: TextView = itemView.findViewById(R.id.tvCreatedAt)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_staff_sent_message, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val msg = messages[position]

        holder.tvTitle.text = msg.title
        holder.tvContent.text = msg.content
        holder.tvCreatedAt.text = "Created At: ${msg.created_at}"

        // Helper function to show/hide fields dynamically
        fun setField(textView: TextView, value: String?, prefix: String) {
            if (!value.isNullOrEmpty() && value != "NULL") {
                textView.visibility = View.VISIBLE
                textView.text = "$prefix $value"
            } else {
                textView.visibility = View.GONE
            }
        }

        setField(holder.tvRecipientType, msg.recipient_type, "Recipient:")
        setField(holder.tvDepartment, msg.department, "Department:")
        setField(holder.tvYear, msg.year, "Year:")
        setField(holder.tvDesignation, msg.designation, "Designation:")
        setField(holder.tvAttachment, msg.attachment, "Attachment:")
    }

    override fun getItemCount(): Int = messages.size
}
