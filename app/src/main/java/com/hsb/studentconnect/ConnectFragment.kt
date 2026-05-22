package com.hsb.studentconnect

import android.content.Context
import android.os.Bundle
import android.transition.TransitionManager
import android.view.View
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ConnectFragment : Fragment(R.layout.fragment_connect) {

    private lateinit var studentList: List<StudentModel>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val rootConnect = view.findViewById<ConstraintLayout>(R.id.rootConnect)
        val etSearch = view.findViewById<EditText>(R.id.etSearchConnect)
        val ivSearchIcon = view.findViewById<ImageView>(R.id.ivSearchIcon)
        val rvStudents = view.findViewById<RecyclerView>(R.id.rvStudents)
        val tvWelcome = view.findViewById<TextView>(R.id.tvWelcome)
        val tvEmptyMessage = view.findViewById<TextView>(R.id.tvEmptyMessage)
        val tvSuggestionTitle = view.findViewById<TextView>(R.id.tvSuggestionTitle)
        val layoutTags = view.findViewById<LinearLayout>(R.id.layoutTags)

        // 1. DATA SINH VIÊN
        studentList = listOf(
            StudentModel("Minh Anh", "MET 1", listOf("Strategy", "Lean Startup", "Project Roadmap"), "Winner of MET Innovation Challenge 2025"),
            StudentModel("Hoang Nam", "MAC 2", listOf("SEO", "Content Strategy", "Consumer Behavior"), "Outstanding Marketing Intern at VinGroup"),
            StudentModel("Khanh An", "HAT 3", listOf("KPI Design", "Recruitment", "Organizational Culture"), "Top 10 Future HR Leader Competition"),
            StudentModel("Thanh Thao", "HAS 1", listOf("Healthcare Admin", "Patient Experience", "Service Blueprint"), "Volunteer Leader for Community Health Project"),
            StudentModel("Duc Viet", "MAS 2", listOf("Cybersecurity", "Data Encryption", "Risk Assessment"), "Global Certified Cybersecurity Associate"),
            StudentModel("Quoc Bao", "BNS 4", listOf("Crisis Management", "Risk Forecasting", "Strategic Intelligence"), "Excellent Research on Modern Security Issues")
        )

        // 2. TỪ ĐIỂN TỪ VỰNG THEO NGÀNH
        val industryMap = mapOf(
            "MET" to listOf("code", "python", "programming", "tech", "software", "startup", "innovation"),
            "MAC" to listOf("ads", "facebook", "tiktok", "design", "creative", "branding", "sales"),
            "HAT" to listOf("hiring", "people", "training", "interview", "salary", "bonus"),
            "HAS" to listOf("medical", "doctor", "hospital", "clinic", "health", "care"),
            "MAS" to listOf("hacker", "firewall", "data", "privacy", "crypto", "it"),
            "BNS" to listOf("emergency", "safety", "threat", "police", "military", "disaster")
        )

        rvStudents.layoutManager = LinearLayoutManager(requireContext())

        fun slideUpHeader() {
            TransitionManager.beginDelayedTransition(rootConnect)
            val constraintSet = ConstraintSet()
            constraintSet.clone(rootConnect)
            constraintSet.clear(R.id.searchContainer, ConstraintSet.BOTTOM)
            constraintSet.setVerticalBias(R.id.searchContainer, 0f)
            constraintSet.applyTo(rootConnect)
            tvWelcome.animate().alpha(0f).setDuration(300).start()
            layoutTags.animate().alpha(0f).setDuration(300).start()
        }

        fun performSearch() {
            val query = etSearch.text.toString().trim().lowercase()

            // Ẩn toàn bộ trạng thái cũ trước khi tính toán search mới
            tvEmptyMessage.visibility = View.GONE
            tvSuggestionTitle.visibility = View.GONE
            rvStudents.visibility = View.GONE

            if (query.length < 3) {
                tvEmptyMessage.visibility = View.VISIBLE
                tvEmptyMessage.text = "Please enter at least 3 characters!"
                return
            }

            slideUpHeader()

            // Bước A: Tìm kiếm chính xác trong Skills
            var filteredList = studentList.filter { student ->
                student.skills.any { it.lowercase().contains(query) }
            }

            // Bước B: Nếu không thấy, tìm theo trường từ vựng ngành học
            var suggestionText = ""
            if (filteredList.isEmpty()) {
                val relatedIndustry = industryMap.entries.find { entry ->
                    entry.value.any { it.contains(query) || query.contains(it) }
                }?.key

                if (relatedIndustry != null) {
                    filteredList = studentList.filter { it.className.startsWith(relatedIndustry) }
                    suggestionText = "Related experts in $relatedIndustry industry:"
                }
            }

            // Đổ dữ liệu hiển thị lên giao diện cực kỳ lớp lang, lớp tách biệt
            if (filteredList.isNotEmpty()) {
                if (suggestionText.isNotEmpty()) {
                    tvSuggestionTitle.visibility = View.VISIBLE
                    tvSuggestionTitle.text = suggestionText
                }
                rvStudents.visibility = View.VISIBLE
                rvStudents.adapter = StudentAdapter(filteredList)
            } else {
                tvEmptyMessage.visibility = View.VISIBLE
                tvEmptyMessage.text = "No experts found for '$query'.\nTry keywords like 'Startup', 'Ads', or 'Data'!"
            }

            // Ẩn bàn phím ảo một cách an toàn
            val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(etSearch.windowToken, 0)
            etSearch.clearFocus()
        }

        etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) { performSearch(); true } else false
        }
        ivSearchIcon.setOnClickListener { performSearch() }
    }
}