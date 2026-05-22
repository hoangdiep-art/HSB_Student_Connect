package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ProfileConnectBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_profile_connect, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Logic bấm nút Save Connection -> Hiện Toast tiếng Anh thành công
        view.findViewById<Button>(R.id.btnSaveConnect).setOnClickListener {
            Toast.makeText(context, "Connection profile saved successfully!", Toast.LENGTH_SHORT).show()
            dismiss()
        }
    }

    companion object {
        fun newInstance(): ProfileConnectBottomSheet = ProfileConnectBottomSheet()
    }
}