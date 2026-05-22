package com.hsb.studentconnect.ui.campushub

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.hsb.studentconnect.R

// 1. Định nghĩa Model Class chứa dữ liệu lịch thi
data class ExamItem(
    val subject: String,
    val time: String,
    val room: String,
    val format: String,
    val dotColor: String,
    var isExpanded: Boolean = false
)

// 2. Lớp Adapter quản lý danh sách hiển thị dữ liệu lịch thi
class ExamAdapter(private val examList: List<ExamItem>) :
    RecyclerView.Adapter<ExamAdapter.ExamViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_exam_schedule, parent, false)
        return ExamViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExamViewHolder, position: Int) {
        val exam = examList[position]

        // Gán dữ liệu chuẩn vào các TextView dựa trên file XML của m
        holder.tvExamSubject.text = exam.subject
        holder.tvExamDate.text = "Date: ${exam.time}"
    }

    override fun getItemCount(): Int = examList.size

    // 3. Lớp ViewHolder ánh xạ CHÍNH XÁC các thành phần giao diện từ file XML m gửi
    inner class ExamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvExamSubject: TextView = itemView.findViewById(R.id.tvExamSubject)
        val tvExamDate: TextView = itemView.findViewById(R.id.tvExamDate)
        val vDot: View = itemView.findViewById(R.id.vDot)
        val ivArrow: ImageView = itemView.findViewById(R.id.ivArrow)
    }
}