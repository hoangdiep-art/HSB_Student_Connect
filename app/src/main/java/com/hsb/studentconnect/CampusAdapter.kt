package com.hsb.studentconnect

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// KHÔNG ĐỂ data class CampusItem ở đây nữa vì đã có file riêng rồi!

class CampusAdapter(
    private val items: List<CampusItem>,
    private val onClick: (CampusItem) -> Unit
) : RecyclerView.Adapter<CampusAdapter.CampusViewHolder>() {

    class CampusViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val icon: ImageView = view.findViewById(R.id.ivCampusIcon)
        val label: TextView = view.findViewById(R.id.tvCampusLabel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CampusViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_campus, parent, false)
        return CampusViewHolder(view)
    }

    override fun onBindViewHolder(holder: CampusViewHolder, position: Int) {
        val item = items[position]
        holder.label.text = item.label
        holder.icon.setImageResource(item.iconRes)
        holder.itemView.setOnClickListener { onClick(item) }
    }

    override fun getItemCount() = items.size
}