package com.saveetha.edualert

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(
    private val taskList: MutableList<TaskModel>,
    private val isStaff: Boolean // true for staff, false for students
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.taskTitle)
        val desc: TextView = itemView.findViewById(R.id.taskDesc)
        val deadline: TextView = itemView.findViewById(R.id.taskDeadline)
        val editBtn: Button = itemView.findViewById(R.id.editBtn)
        val deleteBtn: Button = itemView.findViewById(R.id.deleteBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]

        // Set text
        holder.title.text = task.title
        holder.desc.text = task.description
        holder.deadline.text = "Deadline: ${task.deadline}"

        if (isStaff) {
            holder.editBtn.visibility = View.VISIBLE
            holder.deleteBtn.visibility = View.VISIBLE

            // Edit action
            holder.editBtn.setOnClickListener {
                Toast.makeText(holder.itemView.context, "Implement edit task here", Toast.LENGTH_SHORT).show()
                // You can open a dialog or fragment to edit this task
            }

            // Delete action
            holder.deleteBtn.setOnClickListener {
                taskList.removeAt(position)
                notifyItemRemoved(position)
                notifyItemRangeChanged(position, taskList.size)
                Toast.makeText(holder.itemView.context, "Task deleted", Toast.LENGTH_SHORT).show()
            }
        } else {
            // Students see only text
            holder.editBtn.visibility = View.GONE
            holder.deleteBtn.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = taskList.size
}
