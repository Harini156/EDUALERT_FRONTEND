package com.saveetha.edualert

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.tabs.TabLayout
import com.saveetha.edualert.databinding.ActivityStudentGroupBinding

class StudentGroupActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentGroupBinding
    private lateinit var adapter: StudentGrpAdapter
    private lateinit var allGroups: List<StudentGrp>
    private var currentTab: Int = 0   // 0 = My, 1 = Public, 2 = Private

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentGroupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ---------- RecyclerView ----------
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = StudentGrpAdapter(emptyList()) { group ->
            Toast.makeText(this, "Entering ${group.name}", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to group chat activity
        }
        binding.recyclerView.adapter = adapter

        // ---------- Example Groups (Replace with Firestore / API) ----------
        allGroups = listOf(
            StudentGrp("1", "My Classmates", "my", "Private class group"),
            StudentGrp("2", "AI Public Forum", "public", "Open for all"),
            StudentGrp("3", "Project Team", "private", "Team members only"),
            StudentGrp("4", "Sports Club", "public", "All sports lovers"),
            StudentGrp("5", "Lab Batch", "my", "Batch mates discussion")
        )

        // Load default tab = My Groups
        filterGroupsByTab(0)

        // ---------- Tabs ----------
        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                currentTab = tab.position
                filterGroupsByTab(currentTab)
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        // ---------- Search Bar ----------
        binding.searchBar.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterGroupsByTab(currentTab, s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // ---------- Bottom Navigation ----------
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.student_nav_home -> {
                    Toast.makeText(this, "Home clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.student_nav_messages -> {
                    Toast.makeText(this, "Groups clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.student_nav_settings -> {
                    Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }

    // ---------- Helper: Filter Groups ----------
    private fun filterGroupsByTab(tabIndex: Int, query: String = "") {
        val filtered = when (tabIndex) {
            0 -> allGroups.filter { it.type == "my" }
            1 -> allGroups.filter { it.type == "public" }
            2 -> allGroups.filter { it.type == "private" }
            else -> allGroups
        }.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.description.contains(query, ignoreCase = true)
        }
        adapter.updateData(filtered)
    }
}
