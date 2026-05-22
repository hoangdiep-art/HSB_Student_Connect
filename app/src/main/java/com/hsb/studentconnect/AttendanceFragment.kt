package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class AttendanceFragment : Fragment() {

    // Đây là cách khởi tạo Fragment an toàn nhất để tránh bị crash
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Nhớ kiểm tra tên file xml có đúng là fragment_attendance không nhé
        return inflater.inflate(R.layout.layout_attendance_bottom_sheet, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Hiện tại để trống chỗ này để app chạy lên được giao diện đã
    }
}