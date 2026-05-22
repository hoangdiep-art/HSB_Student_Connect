package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import com.google.android.material.bottomsheet.BottomSheetDialog

class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnNotification = view.findViewById<FrameLayout>(R.id.btnNotification)

        // SỰ KIỆN ẤN CHUÔNG -> MỞ BOTTOM SHEET THÔNG BÁO
        btnNotification.setOnClickListener {
            val bottomSheetDialog = BottomSheetDialog(requireContext())
            val sheetView = layoutInflater.inflate(R.layout.layout_notification_sheet, null)
            bottomSheetDialog.setContentView(sheetView)
            bottomSheetDialog.show()
        }
    }
}