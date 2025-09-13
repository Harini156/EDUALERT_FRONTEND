package com.saveetha.edualert

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.tabs.TabLayout
import com.saveetha.edualert.databinding.ActivityStaffGrpDashboardBinding

class StaffGrpDashboardAct : AppCompatActivity() {

    private lateinit var binding: ActivityStaffGrpDashboardBinding
    private lateinit var adapter: StaffGroupAdapter
    private var allGroups: MutableList<StaffGroup> = mutableListOf()
    private var filteredGroups: MutableList<StaffGroup> = mutableListOf()
    private val loggedInStaffId = 101 // replace with actual logged-in staff ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStaffGrpDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Toolbar setup
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Groups"

        // RecyclerView setup
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StaffGroupAdapter(filteredGroups)
        binding.recyclerView.adapter = adapter

        // Load dummy groups
        loadGroups()

        // Default → My Groups
        filterGroups("MY")

        // Unified filtering function for Tabs
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> filterGroups("MY")
                    1 -> filterGroups("PUBLIC")
                    2 -> filterGroups("PRIVATE")
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        // Search functionality
        binding.searchBar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterGroups(currentTabType(), s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Create Group button
        binding.btnCreateGroup.setOnClickListener {
            startActivity(Intent(this, CreateGroupActivity::class.java))
        }

        // BottomNavigationView filters like tabs
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.staff_nav_home -> { filterGroups("MY"); true }
                R.id.staff_nav_sent -> { filterGroups("PUBLIC"); true }
                R.id.staff_nav_settings -> { filterGroups("PRIVATE"); true }
                else -> false
            }
        }
    }

    private fun loadGroups() {
        allGroups = mutableListOf(
            StaffGroup(1, "AI Club", "AIC123", "Public", "2025-08-01", 101),
            StaffGroup(2, "ML Research", "MLR456", "Private", "2025-08-10", 102),
            StaffGroup(3, "Data Science", "DS789", "Public", "2025-08-15", 101),
            StaffGroup(4, "Android Devs", "AND101", "Private", "2025-08-18", 101)
        )
    }

    private fun filterGroups(type: String, query: String = "") {
        filteredGroups.clear()
        filteredGroups.addAll(allGroups.filter {
            it.creator_id == loggedInStaffId &&
                    (type == "MY" || it.visibility.equals(type, true))
        })

        // Search filter
        if (query.isNotEmpty()) {
            filteredGroups.retainAll { it.group_name.contains(query, ignoreCase = true) }
        }

        adapter.notifyDataSetChanged()
    }

    private fun currentTabType(): String {
        return when (binding.tabLayout.selectedTabPosition) {
            0 -> "MY"
            1 -> "PUBLIC"
            2 -> "PRIVATE"
            else -> "MY"
        }
    }

    // Toolbar menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.groups_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_profile -> { /* navigate to profile */ true }

            R.id.action_logout-> { /* perform logout */ true }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
