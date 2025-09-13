package com.saveetha.edualert

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AnnouncementStuFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AnnouncementStuAdapter
    private val announcementList = ArrayList<AnnouncementStu>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_announcement_stu, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewAnnouncementsStu)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Dummy data (later you can fetch from Firebase/DB)
        announcementList.add(AnnouncementStu("1", "Exam Schedule", "Exam starts next week", "10:30 AM"))
        announcementList.add(AnnouncementStu("2", "Holiday", "College holiday tomorrow", "09:00 AM"))

        adapter = AnnouncementStuAdapter(announcementList)
        recyclerView.adapter = adapter

        return view
    }
}
