package com.hsb.studentconnect

import android.content.Context
import android.content.ContextWrapper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView

// Lớp dữ liệu chứa thông tin Voucher
data class VoucherItem(
    val title: String,
    val value: String,
    val scope: String,
    val iconRes: Int,
    val code: String
)

class VoucherAdapter(private val voucherList: List<VoucherItem>) :
    RecyclerView.Adapter<VoucherAdapter.VoucherViewHolder>() {

    inner class VoucherViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvVoucherTitle)
        val tvValue: TextView = itemView.findViewById(R.id.tvVoucherValue)
        val tvScope: TextView = itemView.findViewById(R.id.tvVoucherScope)
        val btnUse: Button = itemView.findViewById(R.id.btnUseVoucher)
        val ivIcon: ImageView = itemView.findViewById(R.id.ivVoucherIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VoucherViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_voucher, parent, false)
        return VoucherViewHolder(view)
    }

    override fun onBindViewHolder(holder: VoucherViewHolder, position: Int) {
        val item = voucherList[position]
        holder.tvTitle.text = item.title
        holder.tvValue.text = item.value
        holder.tvScope.text = item.scope
        holder.ivIcon.setImageResource(item.iconRes)

        // XỬ LÝ SỰ KIỆN: Click "Use now" bóc tách Context an toàn tuyệt đối
        holder.btnUse.setOnClickListener { view ->
            var currentContext: Context? = view.context
            var fragmentActivity: FragmentActivity? = null

            // Vòng lặp tìm kiếm FragmentActivity xuyên qua các lớp bọc (Wrapper)
            while (currentContext is ContextWrapper) {
                if (currentContext is FragmentActivity) {
                    fragmentActivity = currentContext
                    break
                }
                currentContext = currentContext.baseContext
            }

            // Kích hoạt hiển thị Bottom Sheet mã vạch nếu tìm thấy Context chuẩn
            if (fragmentActivity != null) {
                val barcodeSheet = VoucherCodeBottomSheet.newInstance(item.code)
                barcodeSheet.show(fragmentActivity.supportFragmentManager, "VoucherCodeBottomSheet")
            } else {
                // Toast cảnh báo bằng tiếng Anh nếu có trục trặc hệ thống
                Toast.makeText(view.context, "Error: Cannot open voucher panel", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int = voucherList.size
}