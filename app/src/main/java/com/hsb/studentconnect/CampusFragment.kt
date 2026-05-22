package com.hsb.studentconnect

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.ImageView
import android.widget.ViewFlipper
import androidx.fragment.app.Fragment

class CampusFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_campus, container, false)

        // 1. Student ID Card Flip (ViewFlipper)
        val flipperStudentId = view.findViewById<ViewFlipper>(R.id.flipperStudentId)
        flipperStudentId?.setOnClickListener {
            flipperStudentId.showNext()
        }

        // 2. Map Dashboard Buttons
        val btnSchedule = view.findViewById<View>(R.id.btnSchedule)
        val btnAttendance = view.findViewById<View>(R.id.btnAttendance)
        val btnExam = view.findViewById<View>(R.id.btnExam)
        val btnTuition = view.findViewById<View>(R.id.btnTuition)
        val btnMap = view.findViewById<View>(R.id.btnMap)
        val btnVoucher = view.findViewById<View>(R.id.btnVoucher)

        btnSchedule?.setOnClickListener {
            val scheduleSheet = ScheduleBottomSheet()
            scheduleSheet.show(childFragmentManager, "ScheduleBottomSheet")
        }

        btnAttendance?.setOnClickListener {
            val attendanceSheet = AttendanceBottomSheet()
            attendanceSheet.show(childFragmentManager, "AttendanceBottomSheet")
        }

        btnExam?.setOnClickListener {
            val examDetailSheet = ExamDetailBottomSheet()
            examDetailSheet.show(childFragmentManager, "ExamDetailBottomSheet")
        }

        btnTuition?.setOnClickListener {
            val tuitionSheet = TuitionBottomSheet()
            tuitionSheet.show(childFragmentManager, "TuitionBottomSheet")
        }

        btnMap?.setOnClickListener {
            showCampusMapDialog()
        }

        btnVoucher?.setOnClickListener {
            val voucherSheet = VoucherBottomSheet.newInstance()
            voucherSheet.show(childFragmentManager, "VoucherBottomSheet")
        }

        return view
    }

    // 3. Show Campus Zoomable Map
    private fun showCampusMapDialog() {
        context?.let { ctx ->
            val dialog = Dialog(ctx, android.R.style.Theme_Black_NoTitleBar_Fullscreen)
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
            dialog.setContentView(R.layout.layout_map_dialog)
            dialog.setCancelable(true)

            val imgMap = dialog.findViewById<ImageView>(R.id.photoViewMap)
            val btnCloseMap = dialog.findViewById<ImageView>(R.id.btnCloseMap)

            imgMap?.setImageResource(R.drawable.ic_map)

            var scaleFactor = 1.0f
            val scaleGestureDetector = android.view.ScaleGestureDetector(ctx,
                object : android.view.ScaleGestureDetector.SimpleOnScaleGestureListener() {
                    override fun onScale(detector: android.view.ScaleGestureDetector): Boolean {
                        scaleFactor *= detector.scaleFactor
                        scaleFactor = Math.max(1.0f, Math.min(scaleFactor, 5.0f))
                        imgMap?.scaleX = scaleFactor
                        imgMap?.scaleY = scaleFactor
                        return true
                    }
                })

            imgMap?.setOnTouchListener { _, event ->
                scaleGestureDetector.onTouchEvent(event)
                true
            }

            btnCloseMap?.setOnClickListener {
                dialog.dismiss()
            }

            dialog.show()
        }
    }
}