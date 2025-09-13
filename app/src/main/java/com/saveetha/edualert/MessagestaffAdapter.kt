package com.saveetha.edualert

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageStaffAdapter(private val messages: List<MessageStaff>) :
    RecyclerView.Adapter<MessageStaffAdapter.MessageViewHolder>() {

    class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvMsgTitle)
        val tvBody: TextView = itemView.findViewById(R.id.tvMsgBody)
        val tvInfo: TextView = itemView.findViewById(R.id.tvMsgInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message_staff, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val msg = messages[position]
        holder.tvTitle.text = msg.title
        holder.tvBody.text = msg.body
        holder.tvInfo.text = when {
            msg.dept != null && msg.year != null -> "${msg.dept} - Year ${msg.year}"
            msg.dept != null -> "Dept: ${msg.dept}"
            msg.year != null -> "Year: ${msg.year}"
            else -> "General"
        }
    }

    override fun getItemCount(): Int = messages.size
}
