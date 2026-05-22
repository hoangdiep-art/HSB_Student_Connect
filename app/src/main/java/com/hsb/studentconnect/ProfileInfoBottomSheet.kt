package com.hsb.studentconnect

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.util.Calendar

class ProfileInfoBottomSheet : BottomSheetDialogFragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.bottom_sheet_profile_info, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Ánh xạ trực tiếp từ ID của XML
        val edtDob = view.findViewById<EditText>(R.id.edtDob)
        val btnSaveInfo = view.findViewById<Button>(R.id.btnSaveInfo)

        // 2. Logic mở lịch chọn ngày sinh chuyên nghiệp (DatePicker)
        edtDob?.isFocusable = false
        edtDob?.isClickable = true
        edtDob?.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->
                    // Định dạng hiển thị ngày/tháng/năm (dd/MM/yyyy)
                    val formattedDate = String.format("%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear)
                    edtDob.setText(formattedDate)
                },
                year, month, day
            )
            datePickerDialog.show()
        }

        // 3. Logic bấm nút Save Changes -> Hiện Toast thành công tiếng Anh
        btnSaveInfo?.setOnClickListener {
            Toast.makeText(context, "Profile information updated successfully!", Toast.LENGTH_SHORT).show()
            dismiss()
        }
    }

    companion object {
        fun newInstance(): ProfileInfoBottomSheet = ProfileInfoBottomSheet()
    }
}