package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class TuitionQrBottomSheet : BottomSheetDialogFragment() {

    companion object {
        fun newInstance(): TuitionQrBottomSheet {
            return TuitionQrBottomSheet()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.layout_tuition_qr_bottom_sheet, container, false)
    }
}