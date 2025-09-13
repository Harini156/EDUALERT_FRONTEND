package com.saveetha.edualert

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class AdminNavActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_nav)

        bottomNav = findViewById(R.id.bottomNavigation)

        // Load Home fragment first
        if (savedInstanceState == null) {
            loadFragment(AdminHomeFragment())
        }

        // Handle bottom nav clicks
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(AdminHomeFragment())
                    true
                }
                R.id.nav_sent -> {
                    loadFragment(AdminSentFragment())
                    true
                }
                R.id.nav_settings -> {
                    loadFragment(AdminSettingsFragment())
                    true
                }
                else -> false
            }
        }

        // 🔹 Listen to back stack changes → hide/show nav dynamically
        supportFragmentManager.addOnBackStackChangedListener {
            val currentFragment =
                supportFragmentManager.findFragmentById(R.id.fragmentContainer)
            updateBottomNavVisibility(currentFragment)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()

        updateBottomNavVisibility(fragment)
    }

    private fun updateBottomNavVisibility(fragment: Fragment?) {
        // ❌ Hide BottomNav on these pages
        if (fragment is ProfileAdmin ||
            fragment is ChangePasswordFragment ||
            fragment is HelpSupportFragment ||
            fragment is TermsConditionsFragment) {
            bottomNav.visibility = View.GONE
        } else {
            // ✅ Show on Home, Sent, Settings
            bottomNav.visibility = View.VISIBLE
        }
    }
}
