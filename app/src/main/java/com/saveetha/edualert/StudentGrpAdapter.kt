package com.saveetha.edualert

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentGrpAdapter(
    private var groups: List<StudentGrp>,
    private val onGroupClick: (StudentGrp) -> Unit
) : RecyclerView.Adapter<StudentGrpAdapter.GroupViewHolder>() {

    inner class GroupViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvGroupName)
        val tvDesc: TextView = view.findViewById(R.id.tvGroupDesc)
        val btnEnter: Button = view.findViewById(R.id.btnEnterChat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroupViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student_group, parent, false)
        return GroupViewHolder(view)
    }

    override fun onBindViewHolder(holder: GroupViewHolder, position: Int) {
        val group = groups[position]
        holder.tvName.text = group.name
        holder.tvDesc.text = group.description
        holder.btnEnter.setOnClickListener {
            onGroupClick(group)
        }
    }

    override fun getItemCount() = groups.size

    fun updateData(newGroups: List<StudentGrp>) {
        groups = newGroups
        notifyDataSetChanged()
    }
}
