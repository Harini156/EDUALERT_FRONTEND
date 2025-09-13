package com.saveetha.edualert

import AssignTaskFragment
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class GroupDetailsActivity : AppCompatActivity() {

    private val loggedInUserId = "1"
    private val loggedInUserRole = "staff"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_group_details)

        // Views
        val profileIcon = findViewById<ImageView>(R.id.profileIcon)
        val groupNameText = findViewById<TextView>(R.id.groupNameText)
        val groupDescText = findViewById<TextView>(R.id.groupDescText)
        val createdDateText = findViewById<TextView>(R.id.createdDateText)
        val noOfStudentsText = findViewById<TextView>(R.id.noOfStudentsText)
        val scrollContent = findViewById<ScrollView>(R.id.scrollContent)

        // Buttons
        val assignTaskBtn = findViewById<Button>(R.id.assignTaskBtn)
        val viewTasksBtn = findViewById<Button>(R.id.viewTasksBtn)
        val viewSubmittedTasksBtn = findViewById<Button>(R.id.viewSubmittedTasksBtn)
        val manageResourcesBtn = findViewById<Button>(R.id.manageResourcesBtn)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Profile popup menu
        profileIcon.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.staff_grp_profilemenu, popup.menu)
            popup.setOnMenuItemClickListener { item: MenuItem ->
                when (item.itemId) {
                    R.id.menu_my_profile -> {
                        Toast.makeText(this, "My Profile clicked", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.menu_delete_group -> {
                        Toast.makeText(this, "Delete Group clicked", Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }

        // ✅ Bottom navigation listener → Members, Chat, Announcements
        bottomNavigation.setOnItemSelectedListener { item ->
            scrollContent.visibility = View.GONE // hide dashboard for fragments
            when (item.itemId) {
                R.id.nav_members -> {
                    openFragment(
                        MembersFragment.newInstance(
                            role = loggedInUserRole,
                            userId = loggedInUserId,
                            userName = "Vijayalakshmi"
                        )
                    )
                    true
                }

                R.id.nav_announcements -> {
                    openFragment(AnnouncementFragment())
                    true
                }
                else -> false
            }
        }

        // ScrollView buttons → open fragments in fragmentContainer
        assignTaskBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(AssignTaskFragment())
        }

        viewTasksBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(ViewTasksFragment())
        }

        viewSubmittedTasksBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(SubmittedTaskFragment())
        }

        manageResourcesBtn.setOnClickListener {
            scrollContent.visibility = View.GONE
            openFragment(ManageResourcesFragment.newInstance(loggedInUserRole))
        }

        // Initial dashboard info
        scrollContent.visibility = View.VISIBLE
        groupNameText.text = "Group Name: AI Club"
        groupDescText.text = "Group Description: This group is for AI enthusiasts."
        createdDateText.text = "Created on: 01-Aug-2025"
        noOfStudentsText.text = "No. of Students: 15"
    }

    // Helper function to replace fragment
    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
