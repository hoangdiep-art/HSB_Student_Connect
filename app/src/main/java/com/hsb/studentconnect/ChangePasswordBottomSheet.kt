package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class ChangePasswordBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_change_password, container, false)

        // Sự kiện ấn nút mũi tên quay lại
        val btnBack = view.findViewById<ImageView>(R.id.btnBackPassword)
        btnBack?.setOnClickListener {
            dismiss() // Đối với BottomSheetDialogFragment, dùng dismiss() để đóng là chuẩn bài nhất
        }

        // Sự kiện bấm nút cập nhật
        val btnUpdate = view.findViewById<Button>(R.id.btnUpdatePassword)
        btnUpdate?.setOnClickListener {
            Toast.makeText(context, "Password changed successfully!", Toast.LENGTH_SHORT).show()
            dismiss() // Đổi thành công thì tự đóng cụm vuốt xuống luôn
        }

        return view
    }
}