package com.hsb.studentconnect


import android.animation.ArgbEvaluator
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.*
import androidx.fragment.app.Fragment
import com.google.android.material.progressindicator.CircularProgressIndicator


class StudyFragment : Fragment(R.layout.fragment_study) {


    // Biến để kiểm soát âm thanh - chỉ kêu lần đầu khi vào Tab
    private var isFirstVisit = true
    private var currentGpa = 3.4f


    private lateinit var tvTargetGpa: TextView
    private lateinit var tvAiActionPlan: TextView


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

// Khai báo các View trên màn hình chính (nếu m chưa khai báo)
        val ivEditGoal = view.findViewById<ImageView>(R.id.ivEditGoal)
        tvTargetGpa = view.findViewById<TextView>(R.id.tvTargetGpa) // Đảm bảo đã khai báo biến toàn cục hoặc cục bộ
        tvAiActionPlan = view.findViewById<TextView>(R.id.tvAiActionPlan)

        // CHÍNH LÀ DÒNG NÀY NÈ M! Kích hoạt click cho cái bút
        ivEditGoal.setOnClickListener {
            showEditGoalPopup()
        }
        val gpaProgress = view.findViewById<CircularProgressIndicator>(R.id.gpaProgress)
        val tvGpaValue = view.findViewById<TextView>(R.id.tvGpaValue)
//        val ivEditGoal = view.findViewById<ImageView>(R.id.ivEditGoal)
        tvTargetGpa = view.findViewById(R.id.tvTargetGpa) // Cần ID này trong XML
        tvAiActionPlan = view.findViewById(R.id.tvAiActionPlan) // Dòng text trong Action Plan


        // --- LOGIC 1: CHẠY VÒNG TRÒN (Luôn chạy khi vào Tab) ---
        runProgressAnimation(gpaProgress, tvGpaValue)


        // --- LOGIC 2: TIẾNG "TINH" KHI CHẠY XONG (Chỉ lần đầu) ---
        if (isFirstVisit) {
            // Delay 1.5s để khớp với lúc vòng tròn chạy xong
            view.postDelayed({
                playNotificationSound()
                isFirstVisit = false // Tắt tiếng cho các lần sau
            }, 1500)
        }


//        ivEditGoal.setOnClickListener { showEditGoalPopup() }
    }


    private fun runProgressAnimation(progress: CircularProgressIndicator, text: TextView) {
        ObjectAnimator.ofInt(progress, "progress", 0, 85).apply {
            duration = 1500
            interpolator = DecelerateInterpolator()
            start()
        }
        ValueAnimator.ofFloat(0f, currentGpa).apply {
            duration = 1500
            addUpdateListener { text.text = String.format("%.1f", it.animatedValue as Float) }
            start()
        }
    }


    private fun playNotificationSound() {
        try {
            // Sử dụng context trực tiếp hoặc requireContext()
            val mp = MediaPlayer.create(requireContext(), R.raw.tinh_sound)
            if (mp != null) {
                mp.setOnCompletionListener { mediaPlayer ->
                    mediaPlayer.release()
                }
                mp.start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    private fun showEditGoalPopup() {
        val builder = AlertDialog.Builder(requireContext())
        // 1. Nạp file layout popup_edit_goal.xml
        val popupView = layoutInflater.inflate(R.layout.popup_edit_goal, null)
        builder.setView(popupView)

        val dialog = builder.create()
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        // 2. Tìm chính xác các View bên trong popupView (Đã sửa để khớp với cấu trúc CardView mới)
        val etNewGpa = popupView.findViewById<EditText>(R.id.etNewGpa)
        val btnSave = popupView.findViewById<Button>(R.id.btnSavePopup)

        // Kiểm tra xem View có tìm thấy không để tránh crash
        if (etNewGpa != null && btnSave != null) {
            btnSave.setOnClickListener {
                val input = etNewGpa.text.toString().trim()
                if (input.isNotEmpty()) {
                    // Cập nhật Text Target GPA hiển thị trên màn hình chính
                    tvTargetGpa.text = "Target GPA: $input"

                    // Hiệu ứng nháy màu báo lưu thành công
                    val colorAnim = ObjectAnimator.ofInt(tvTargetGpa, "textColor", Color.BLUE, Color.GREEN, Color.GRAY)
                    colorAnim.setEvaluator(ArgbEvaluator())
                    colorAnim.duration = 1000
                    colorAnim.start()

                    // Cập nhật câu tư vấn AI (Tiếng Anh) dựa theo điểm nhập vào
                    val gpa = input.toFloatOrNull() ?: 0f
                    tvAiActionPlan.text = when {
                        gpa >= 3.8 -> "🔥 AI: Amazing goal! Stay focused on your core major subjects to maintain this elite score."
                        gpa >= 3.4 -> "💪 AI: Great ambition! Focus on improving your lower-grade subjects in the next semester."
                        gpa >= 3.0 -> "📈 AI: Good progress. Consistency is key to reaching your target GPA."
                        else -> "☕ AI: Keep trying! Balance your study time and participate more in academic workshops."
                    }

                    dialog.dismiss()
                } else {
                    Toast.makeText(requireContext(), "Please enter a valid GPA", Toast.LENGTH_SHORT).show()
                }
            }
        }

        dialog.show()
    }
}

