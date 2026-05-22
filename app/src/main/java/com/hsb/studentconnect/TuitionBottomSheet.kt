package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.card.MaterialCardView

class TuitionBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.layout_tuition_bottom_sheet, container, false)

        // Ánh xạ toàn bộ vùng Card khoản chưa đóng tiền
        val cardUnpaid = view.findViewById<MaterialCardView>(R.id.cardUnpaid)

        // Gán sự kiện click cho cả chiếc Card -> Click bất cứ đâu trên Card đều mở được QR lập tức
        cardUnpaid?.setOnClickListener {
            val qrSheet = TuitionQrBottomSheet.newInstance()
            // Sử dụng childFragmentManager để hiển thị Dialog đè độc lập chuẩn quy trình Android
            qrSheet.show(childFragmentManager, "TuitionQrBottomSheet")
        }

        return view
    }

    companion object {
        fun newInstance(): TuitionBottomSheet {
            return TuitionBottomSheet()
        }
    }
}