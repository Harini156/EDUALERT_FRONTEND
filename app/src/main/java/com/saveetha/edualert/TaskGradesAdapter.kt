package com.saveetha.edualert

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskGradesAdapter(
    private val taskList: List<TaskGradesModel>
) : RecyclerView.Adapter<TaskGradesAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.taskTitle)
        val desc: TextView = itemView.findViewById(R.id.taskDesc)
        val deadline: TextView = itemView.findViewById(R.id.taskDeadline)
        val grade: TextView = itemView.findViewById(R.id.taskGrade)
        val feedback: TextView = itemView.findViewById(R.id.taskFeedback)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task_grades, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]
        holder.title.text = task.title
        holder.desc.text = task.description
        holder.deadline.text = "Deadline: ${task.deadline}"
        holder.grade.text = "Grade: ${task.grade}"
        holder.feedback.text = "Feedback: ${task.feedback}"
    }

    override fun getItemCount(): Int = taskList.size
}
