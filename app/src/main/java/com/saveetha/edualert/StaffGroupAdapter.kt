package com.saveetha.edualert

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.saveetha.edualert.databinding.ItemGroupCardBinding

class StaffGroupAdapter(private val groupList: List<StaffGroup>) :
    RecyclerView.Adapter<StaffGroupAdapter.GroupViewHolder>() {

    inner class GroupViewHolder(val binding: ItemGroupCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GroupViewHolder {
        val binding = ItemGroupCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GroupViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GroupViewHolder, position: Int) {
        val group = groupList[position]
        holder.binding.groupName.text = group.group_name
        holder.binding.groupCode.text = "Code: ${group.group_code}"
        holder.binding.visibility.text = "Type: ${group.visibility}"
        holder.binding.createdAt.text = "Created: ${group.created_at}"
    }

    override fun getItemCount(): Int = groupList.size
}
