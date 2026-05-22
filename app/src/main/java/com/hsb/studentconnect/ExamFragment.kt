package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class ExamFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_exam_calendar, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.cardMarketing)?.setOnClickListener {
            showDetail()
        }

        view.findViewById<View>(R.id.cardFinance)?.setOnClickListener {
            showDetail()
        }
    }

    private fun showDetail() {
        // Gọi thẳng đường dẫn tuyệt đối đến Class, cam đoan không bao giờ sợ lỗi Unresolved reference nữa
        val sheet = com.hsb.studentconnect.ExamDetailBottomSheet.newInstance()
        sheet.show(childFragmentManager, "ExamDetail")
    }
}