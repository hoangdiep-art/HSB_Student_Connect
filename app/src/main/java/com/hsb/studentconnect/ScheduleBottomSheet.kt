package com.hsb.studentconnect

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

// Cấu trúc dữ liệu chứa đủ Thông tin và Màu sắc chấm
data class TimetableItem(
    val dayIndex: Int, // 0: Mon, 1: Tue...
    val time: String,
    val subject: String,
    val location: String,
    val dotColor: String // Mã màu HEX
)

class ScheduleBottomSheet : BottomSheetDialogFragment() {

    private lateinit var rvSchedule: RecyclerView
    private lateinit var daysList: List<TextView>
    private var currentFilteredList = mutableListOf<TimetableItem>()

    // DATA TỔNG: Đã random phòng học INS (6 tầng), B1 (4 tầng) & Thứ 5 đi BAVIECO
    private val masterData = listOf(
        // Thứ 2 (20/4)
        TimetableItem(0, "08:00 - 12:00", "Marketing Strategy", "Room 302 - Building INS", "#0D47A1"),
        TimetableItem(0, "13:30 - 16:30", "Corporate Finance", "Room 205 - Building B1", "#2E7D32"),

        // Thứ 3 (21/4)
        TimetableItem(1, "08:00 - 12:00", "Marketing Strategy", "Room 401 - Building B1", "#0D47A1"),
        TimetableItem(1, "13:30 - 16:30", "Corporate Finance", "Room 505 - Building INS", "#2E7D32"),

        // Thứ 4 (22/4)
        TimetableItem(2, "08:00 - 12:00", "Marketing Strategy", "Room 201 - Building INS", "#0D47A1"),
        TimetableItem(2, "13:30 - 16:30", "Corporate Finance", "Room 105 - Building B1", "#2E7D32"),

        // Thứ 5 (23/4) - Đi trải nghiệm thực tế
        TimetableItem(3, "08:00 - 12:00", "Corporate Finance", "Field Trip - BAVIECO", "#0D47A1"),
        TimetableItem(3, "13:30 - 16:30", "Corporate Finance", "Field Trip - BAVIECO", "#2E7D32"),

        // Thứ 6 (24/4) - Chỉ học sáng
        TimetableItem(4, "08:00 - 12:00", "Marketing Strategy", "Room 601 - Building INS", "#0D47A1")
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.layout_schedule_bottom_sheet, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvSchedule = view.findViewById(R.id.rvScheduleTimeline)
        rvSchedule.layoutManager = LinearLayoutManager(requireContext())

        // Khởi tạo danh sách các nút Thứ
        daysList = listOf(
            view.findViewById(R.id.dayM), view.findViewById(R.id.dayT),
            view.findViewById(R.id.dayW), view.findViewById(R.id.dayTh),
            view.findViewById(R.id.dayF), view.findViewById(R.id.dayS),
            view.findViewById(R.id.daySu)
        )

        // Mặc định chọn Thứ 2 khi vừa mở
        selectDay(0)

        // Bắt sự kiện click cho từng ngày
        daysList.forEachIndexed { index, textView ->
            textView.setOnClickListener { selectDay(index) }
        }
    }

    private fun selectDay(index: Int) {
        // 1. Đổi UI các nút ngày
        daysList.forEachIndexed { i, tv ->
            if (i == index) {
                tv.setTextColor(Color.WHITE)
                tv.setBackgroundResource(R.drawable.bg_icon_hsb) // Nền xanh khi được chọn
                tv.backgroundTintList = android.content.res.ColorStateList.valueOf(Color.parseColor("#2E7D32"))
            } else {
                tv.setTextColor(Color.parseColor("#666666"))
                tv.background = null
            }
        }

        // 2. Lọc dữ liệu theo ngày được bấm
        currentFilteredList.clear()
        currentFilteredList.addAll(masterData.filter { it.dayIndex == index })

        // 3. Cập nhật danh sách hiển thị
        rvSchedule.adapter = DynamicAdapter(currentFilteredList)
    }

    inner class DynamicAdapter(private val items: List<TimetableItem>) : RecyclerView.Adapter<DynamicAdapter.ViewHolder>() {
        inner class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
            val tvTime = v.findViewById<TextView>(R.id.tvTime)
            val tvSubject = v.findViewById<TextView>(R.id.tvSubject)
            val tvLocation = v.findViewById<TextView>(R.id.tvLocation)
            val dot = v.findViewById<View>(R.id.dot)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            return ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_schedule_timeline, parent, false))
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val data = items[position]
            holder.tvTime.text = data.time
            holder.tvSubject.text = data.subject
            holder.tvLocation.text = data.location
            // Đổi màu chấm Sáng/Chiều
            holder.dot.backgroundTintList = android.content.res.ColorStateList.valueOf(Color.parseColor(data.dotColor))
        }
        override fun getItemCount() = items.size
    }
}