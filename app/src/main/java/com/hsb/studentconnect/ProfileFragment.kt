package com.hsb.studentconnect

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        // ==========================================
        // THÀNH PHẦN MỚI THÊM: MỞ 2 BOTTOM SHEET THÔNG TIN
        // ==========================================

        // 1. PROFILE INFORMATION BUTTON
        val btnMenuProfileInfo = view.findViewById<LinearLayout>(R.id.btnMenuProfileInfo)
        btnMenuProfileInfo?.setOnClickListener {
            val infoSheet = ProfileInfoBottomSheet.newInstance()
            infoSheet.show(parentFragmentManager, "ProfileInfoBottomSheet")
        }

        // 1b. PROFILE CONNECTION BUTTON
        val btnMenuProfileConnect = view.findViewById<LinearLayout>(R.id.btnMenuProfileConnect)
        btnMenuProfileConnect?.setOnClickListener {
            val connectSheet = ProfileConnectBottomSheet.newInstance()
            connectSheet.show(parentFragmentManager, "ProfileConnectBottomSheet")
        }

        // ==========================================
        // CÁC CHỨC NĂNG CÓ SẴN CỦA M
        // ==========================================

        // 2. CHANGE PASSWORD BUTTON
        val btnMenuPassword = view.findViewById<LinearLayout>(R.id.btnMenuPassword)
        btnMenuPassword?.setOnClickListener {
            val changePasswordSheet = ChangePasswordBottomSheet()
            changePasswordSheet.show(parentFragmentManager, "ChangePasswordBottomSheet")
        }

        // 3. NOTIFICATION SETTINGS BUTTON -> ĐÃ SỬA: Mở hẳn Bottom Sheet cài đặt vuốt lên chuyên nghiệp
        val btnMenuNotification = view.findViewById<LinearLayout>(R.id.btnMenuNotification)
        btnMenuNotification?.setOnClickListener {
            val notificationSheet = NotificationSettingsBottomSheet()
            notificationSheet.show(parentFragmentManager, "NotificationSettingsBottomSheet")
        }

        // 4. LOGOUT BUTTON -> ĐÃ SỬA: Đăng xuất và đá văng về màn hình LoginActivity
        val btnLogout = view.findViewById<LinearLayout>(R.id.btnLogout)
        btnLogout?.setOnClickListener {
            // Hiện Toast tiếng Anh thông báo thành công
            Toast.makeText(context, "Logging out from system...", Toast.LENGTH_SHORT).show()

            // Tạo Intent để chuyển về màn hình LoginActivity
            val intent = Intent(activity, LoginActivity::class.java)

            // Xoá sạch toàn bộ các màn hình đã mở trước đó (Home/Profile)
            // Việc này giúp user không thể bấm nút Back trên điện thoại để quay lại app sau khi đã Log out
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)

            // Đóng luôn Activity hiện tại (MainActivity)
            activity?.finish()
        }

        return view
    }
}