package com.saveetha.edualert

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StudentResourceAdapter(
    private val resourceList: List<StudentResourceModel>
) : RecyclerView.Adapter<StudentResourceAdapter.ResourceViewHolder>() {

    inner class ResourceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.resourceTitle)
        val description: TextView = itemView.findViewById(R.id.resourceDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResourceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_student_resource, parent, false)
        return ResourceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ResourceViewHolder, position: Int) {
        val resource = resourceList[position]
        holder.title.text = resource.title
        holder.description.text = resource.description

        // Open link when clicking on item
        holder.itemView.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(resource.link))
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = resourceList.size
}
