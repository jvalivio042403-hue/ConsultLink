package com.example.consultlink.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.consultlink.databinding.ItemUserBinding
import com.example.consultlink.model.User

class UserAdapter(
    private val users: List<User>,
    private val onToggleActive: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    class UserViewHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val u = users[position]
        holder.binding.tvUserName.text = "${u.fullName} (${u.role.name})"
        val statusStr = if (u.isActive) "Active" else "Deactivated"
        holder.binding.tvUserRoleDept.text = "${u.department} • Status: $statusStr"
        holder.binding.btnToggleActive.text = if (u.isActive) "Deactivate" else "Activate"
        holder.binding.btnToggleActive.setOnClickListener { onToggleActive(u) }
    }

    override fun getItemCount(): Int = users.size
}
