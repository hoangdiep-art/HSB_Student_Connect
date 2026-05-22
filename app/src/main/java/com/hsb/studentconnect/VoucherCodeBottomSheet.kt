package com.hsb.studentconnect

import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class VoucherCodeBottomSheet : BottomSheetDialogFragment() {

    private var voucherCode: String = "6756413954063"

    companion object {
        fun newInstance(code: String): VoucherCodeBottomSheet {
            val fragment = VoucherCodeBottomSheet()
            fragment.voucherCode = code
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.layout_voucher_code_dialog, container, false)

        val txtVoucherCode = view.findViewById<TextView>(R.id.txtVoucherCode)
        val btnCopyCode = view.findViewById<LinearLayout>(R.id.btnCopyCode)

        // Hiển thị mã code tương ứng với từng loại Voucher
        txtVoucherCode?.text = voucherCode

        // Logic sao chép mã code vào Clipboard hệ thống
        btnCopyCode?.setOnClickListener {
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = android.content.ClipData.newPlainText("Voucher Code", voucherCode)
            clipboard.setPrimaryClip(clip)

            // Bắn Toast tiếng Anh thông báo thành công chuẩn chỉ
            Toast.makeText(context, "Voucher code copied to clipboard!", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}