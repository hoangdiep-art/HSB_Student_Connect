package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class AttendanceBottomSheet : BottomSheetDialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Gọi cái file giao diện XML của m ra đây này
        return inflater.inflate(R.layout.layout_attendance_bottom_sheet, container, false)
    }
}