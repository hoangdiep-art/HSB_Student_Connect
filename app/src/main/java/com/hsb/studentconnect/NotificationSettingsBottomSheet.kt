package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.widget.SwitchCompat
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class NotificationSettingsBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // ĐÃ ĐỔI: Nhúng chuẩn file layout riêng biệt vừa tạo
        val view = inflater.inflate(R.layout.fragment_notification_settings, container, false)

        val switchPush = view.findViewById<SwitchCompat>(R.id.switchPushNotification)
        val btnClose = view.findViewById<Button>(R.id.btnCloseNotification)

        // Xử lý sự kiện gạt công tắc On/Off (Bằng tiếng Anh chuẩn)
        switchPush?.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(context, "Push notifications enabled", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Push notifications disabled", Toast.LENGTH_SHORT).show()
            }
        }

        // Bấm nút Close để đóng trượt xuống mượt mà
        btnClose?.setOnClickListener {
            dismiss()
        }

        return view
    }
}