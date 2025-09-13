package com.saveetha.edualert

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class TaskSubmissionAdapter(
    private val context: Context,
    private val submissions: MutableList<TaskSubmission>
) : RecyclerView.Adapter<TaskSubmissionAdapter.SubmissionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubmissionViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_submitted_task, parent, false)
        return SubmissionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SubmissionViewHolder, position: Int) {
        val submission = submissions[position]
        holder.tvStudentName.text = submission.studentName
        holder.tvFileName.text = submission.fileName
        holder.tvSubmittedAt.text = "Submitted on: ${submission.submittedAt}"

        holder.itemView.setOnClickListener {
            Toast.makeText(context, "Opening ${submission.fileName}", Toast.LENGTH_SHORT).show()
            // TODO: open/download file
        }
    }

    override fun getItemCount(): Int = submissions.size

    class SubmissionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvStudentName: TextView = itemView.findViewById(R.id.tvStudentName)
        val tvFileName: TextView = itemView.findViewById(R.id.tvFileName)
        val tvSubmittedAt: TextView = itemView.findViewById(R.id.tvSubmittedAt)
    }
}
