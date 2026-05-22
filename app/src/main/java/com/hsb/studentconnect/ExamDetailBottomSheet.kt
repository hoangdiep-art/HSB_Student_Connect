package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ExamDetailBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Ánh xạ file giao diện XML chứa dấu chấm tròn và in đậm Midterm/Final
        return inflater.inflate(R.layout.layout_exam_detail_bottom_sheet, container, false)
    }

    companion object {
        const val TAG = "ExamDetailBottomSheet"

        fun newInstance(): ExamDetailBottomSheet {
            return ExamDetailBottomSheet()
        }
    }
}