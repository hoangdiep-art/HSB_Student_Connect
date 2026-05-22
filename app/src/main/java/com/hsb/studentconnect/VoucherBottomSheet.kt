package com.hsb.studentconnect

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class VoucherBottomSheet : BottomSheetDialogFragment() {

    // Thêm companion object vào đây để CampusFragment gọi được hàm .newInstance()
    companion object {
        fun newInstance(): VoucherBottomSheet {
            return VoucherBottomSheet()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Sử dụng đúng file layout chứa danh sách voucher của m
        val view = inflater.inflate(R.layout.layout_voucher_bottom_sheet, container, false)

        val rvVoucher = view.findViewById<RecyclerView>(R.id.rvVouchers) // Thay đúng ID RecyclerView trong XML của m

        // Khởi tạo danh sách dữ liệu mẫu kèm mã code vạch riêng biệt ở cuối mỗi dòng
        val listVouchers = listOf(
            VoucherItem("Birthday Reward", "50,000đ voucher", "Applicable at the school canteen (CLC)", R.drawable.ic_voucher, "6756413954063"),
            VoucherItem("Breakfast Combo", "20,000đ voucher", "Applies to bread and milk at Canteen", R.drawable.ic_voucher, "8492014857392"),
            VoucherItem("Student Discount", "15,000đ voucher", "Applied for learning materials", R.drawable.ic_voucher, "1039582048573")
        )

        rvVoucher?.layoutManager = LinearLayoutManager(context)
        rvVoucher?.adapter = VoucherAdapter(listVouchers)

        return view
    }
}