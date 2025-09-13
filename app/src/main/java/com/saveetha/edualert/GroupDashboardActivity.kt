package com.saveetha.edualert

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class StudentGroupDashboardActivity : AppCompatActivity() {

    private val loggedInUserId = "1"
    private val loggedInUserRole = "student"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_group_dashboard)

        // Views
        val profileIcon = findViewById<ImageView>(R.id.profileIcon)
        val groupNameText = findViewById<TextView>(R.id.groupNameText)
        val groupDescText = findViewById<TextView>(R.id.groupDescriptionText)
        val createdDateText = findViewById<TextView>(R.id.createdByText)
        val scrollContent = findViewById<ScrollView>(R.id.scrollView)

        // Buttons on dashboard
        val viewTaskBtn = findViewById<View>(R.id.viewTaskBtn)
        val submitTaskBtn = findViewById<View>(R.id.submitTaskBtn)
        val gradesBtn = findViewById<View>(R.id.gradesFeedbackBtn)
        val resourcesBtn = findViewById<View>(R.id.resourcesBtn)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Profile popup menu
        profileIcon.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.profile_menu, popup.menu)
            popup.setOnMenuItemClickListener { item: MenuItem ->
                when (item.itemId) {
                    R.id.menu_my_profile -> {
                        Toast.makeText(this, "My Profile clicked", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.menu_leave_group -> {
                        Toast.makeText(this, "Leave Group clicked", Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }

        // Dashboard buttons → open fragments
        viewTaskBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(ViewTasksFragment())
        }

        submitTaskBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(SubmitTaskFragment())
        }

        gradesBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(StudentGradesFragment())
        }

        resourcesBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(StudentResources.newInstance(loggedInUserRole))
        }

        // Bottom navigation → Members, Chat, Announcements
        bottomNavigation.setOnItemSelectedListener { item ->
            scrollContent.visibility = View.GONE
            when (item.itemId) {
                R.id.nav_members -> {
                    openFragment(
                        MembersFragment.newInstance(
                            loggedInUserRole,
                            loggedInUserId,
                            "Vijayalakshmi"
                        )
                    )
                    true
                }
             //   R.id.nav_chat -> {
                 //   openFragment(GroupChatFragment())
               //     true
              //  }
                R.id.nav_announcements -> {
                    openFragment(AnnouncementFragment())
                    true
                }
                else -> false
            }
        }

        // Initial dashboard info
        scrollContent.visibility = View.VISIBLE
        groupNameText.text = "Group Name: AI Club"
        groupDescText.text = "Description: AI enthusiasts collaborating."
        createdDateText.text = "Created by: Mr. Arun Kumar"
    }

    // Helper function to replace fragment
    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
