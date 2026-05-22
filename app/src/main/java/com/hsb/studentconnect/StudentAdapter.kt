package com.hsb.studentconnect

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class StudentAdapter(private val list: List<StudentModel>) :
    RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val name: TextView = v.findViewById(R.id.tvName)
        val clazz: TextView = v.findViewById(R.id.tvClass)
        val achievement: TextView = v.findViewById(R.id.tvAchievement) // Sửa desc thành achievement
        val layoutTags: LinearLayout = v.findViewById(R.id.layoutTags) // Layout chứa các tag
        val btn: Button = v.findViewById(R.id.btnConnectItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_student, parent, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        // 1. Gán các thông tin cơ bản
        holder.name.text = item.name
        holder.clazz.text = item.className
        holder.achievement.text = item.achievement

        // 2. Logic vẽ Tag kỹ năng tự động
        holder.layoutTags.removeAllViews() // Xóa tag cũ để tránh bị lặp khi scroll
        item.skills.forEach { skill ->
            val tagView = TextView(holder.itemView.context).apply {
                text = skill
                textSize = 12f
                setTextColor(Color.parseColor("#555555"))
                setPadding(24, 8, 24, 8)
                // Cần file rounded_tag_background trong drawable để có bo góc
                background = ContextCompat.getDrawable(context, R.drawable.rounded_tag_background)

                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 0, 16, 0) // Khoảng cách giữa các tag
                layoutParams = params
            }
            holder.layoutTags.addView(tagView)
        }

        // 3. Xử lý nút Connect
        holder.btn.setOnClickListener {
            Toast.makeText(it.context, "Request sent to ${item.name}", Toast.LENGTH_SHORT).show()

            holder.btn.text = "Pending"
            holder.btn.isEnabled = false
            holder.btn.backgroundTintList = ColorStateList.valueOf(Color.LTGRAY)
        }
    }

    override fun getItemCount() = list.size
}