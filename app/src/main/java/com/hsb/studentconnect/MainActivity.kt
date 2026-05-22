package com.hsb.studentconnect

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Bộ màu sắc xanh đậm logo khi ấn tab
        val states = arrayOf(
            intArrayOf(android.R.attr.state_checked),
            intArrayOf(-android.R.attr.state_checked)
        )
        val colors = intArrayOf(
            Color.parseColor("#002060"),
            Color.parseColor("#888888")
        )
        val navigationColorStateList = ColorStateList(states, colors)
        bottomNavigation.itemIconTintList = navigationColorStateList

        // Mặc định ban đầu vào màn hình Dashboard (Home)
        if (savedInstanceState == null) {
            loadFragment(DashboardFragment())
        }

        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(DashboardFragment())
                    true
                }
                R.id.nav_study -> {
                    loadFragment(StudyFragment()) // Thay đổi đúng tên file Fragment Study của m nếu khác nhé
                    true
                }
                R.id.nav_campus -> {
                    loadFragment(CampusFragment())
                    true
                }
                R.id.nav_connect -> {
                    loadFragment(ConnectFragment())
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}