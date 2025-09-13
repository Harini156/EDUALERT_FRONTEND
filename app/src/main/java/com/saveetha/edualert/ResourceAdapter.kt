package com.saveetha.edualert

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ResourceAdapter(
    private val items: MutableList<Resource>,
    private val isStaff: Boolean,                                        // true = show delete
    private val onDeleteClick: ((resource: Resource, position: Int) -> Unit)? = null,
    private val onOpenClick: ((resource: Resource) -> Unit)? = null
) : RecyclerView.Adapter<ResourceAdapter.ResourceViewHolder>() {

    inner class ResourceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDesc: TextView = itemView.findViewById(R.id.tvDesc)
        val tvFileName: TextView = itemView.findViewById(R.id.tvFileName)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResourceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_resource, parent, false)
        return ResourceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ResourceViewHolder, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.title
        holder.tvDesc.text = item.desc
        holder.tvFileName.text = item.fileName

        holder.itemView.setOnClickListener { onOpenClick?.invoke(item) }

        if (isStaff) {
            holder.btnDelete.visibility = View.VISIBLE
            holder.btnDelete.setOnClickListener {
                val pos = holder.adapterPosition

                if (pos != RecyclerView.NO_POSITION) {
                    onDeleteClick?.invoke(items[pos], pos)
                }
            }
        } else {
            holder.btnDelete.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int = items.size

    fun removeAt(position: Int) {
        if (position in items.indices) {
            items.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position, items.size - position)
        }
    }

    fun add(item: Resource) {
        items.add(0, item)
        notifyItemInserted(0)
    }
}
