package com.saveetha.edualert

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AnnouncementFragment : Fragment() {

    private lateinit var rvAnnouncements: RecyclerView
    private lateinit var adapter: AnnouncementAdapter
    private val announcements = mutableListOf<Announcement>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_announcements, container, false)

        // Header Text
        val tvHeader = view.findViewById<TextView>(R.id.tvHeader)
        tvHeader.text = "New Announcement"

        // RecyclerView setup
        rvAnnouncements = view.findViewById(R.id.rvAnnouncements)
        rvAnnouncements.layoutManager = LinearLayoutManager(requireContext())
        adapter = AnnouncementAdapter(announcements)
        rvAnnouncements.adapter = adapter

        // FloatingActionButton
        val fabAddAnnouncement = view.findViewById<FloatingActionButton>(R.id.fabAddAnnouncement)
        fabAddAnnouncement.setOnClickListener {
            val intent = Intent(requireContext(), AnnouncementFragment::class.java)
            startActivityForResult(intent, 100) // request code for result
        }

        // Dummy old posts
        announcements.add(Announcement("Staff - Gnapika", "Mar 26", "Assignment uploaded", "java.pdf"))
        announcements.add(Announcement("Student - Rajan", "Mar 27", "Sir, please explain Q3", null))
        adapter.notifyDataSetChanged()

        return view
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == AppCompatActivity.RESULT_OK) {
            val message = data?.getStringExtra("message") ?: return
            announcements.add(0, Announcement("You", "Today", message, null))
            adapter.notifyItemInserted(0)
            rvAnnouncements.scrollToPosition(0)
        }
    }
}
