package com.example.consultlink.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.consultlink.databinding.ItemFacultyBinding
import com.example.consultlink.model.User

class FacultyAdapter(
    private var facultyList: List<User>,
    private val openSlotsMap: Map<String, Int>,
    private val onFacultyClick: (User) -> Unit
) : RecyclerView.Adapter<FacultyAdapter.FacultyViewHolder>() {

    class FacultyViewHolder(val binding: ItemFacultyBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FacultyViewHolder {
        val binding = ItemFacultyBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FacultyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FacultyViewHolder, position: Int) {
        val faculty = facultyList[position]
        holder.binding.tvFacultyName.text = faculty.fullName
        holder.binding.tvFacultyDepartment.text = "${faculty.department} • ${faculty.email}"
        val openCount = openSlotsMap[faculty.userId] ?: 0
        holder.binding.tvOpenSlotsCount.text = "$openCount available consultation slots"
        holder.itemView.setOnClickListener { onFacultyClick(faculty) }
    }

    override fun getItemCount(): Int = facultyList.size
}
