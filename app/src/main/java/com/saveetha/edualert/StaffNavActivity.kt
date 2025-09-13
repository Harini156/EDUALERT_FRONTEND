package com.saveetha.edualert

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class StaffNavActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_staff_nav)

        val designation = intent.getStringExtra("designation") ?: ""
        val staffType = intent.getStringExtra("staff_type") ?: ""

        val navView: BottomNavigationView = findViewById(R.id.bottomNavigation)

        // Load correct fragment based on designation
        if (designation == "hod") {
            loadFragment(StaffHodFragment())
        } else {
            val fragment = StaffFragment().apply {
                arguments = Bundle().apply {
                    putString("staff_type", staffType) // ✅ pass staff_type
                }
            }
            loadFragment(fragment)
        }

        navView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    if (designation == "hod") {
                        loadFragment(StaffHodFragment())
                    } else {
                        val fragment = StaffFragment().apply {
                            arguments = Bundle().apply {
                                putString("staff_type", staffType)
                            }
                        }
                        loadFragment(fragment)
                    }
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(StaffProfileFragment())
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
