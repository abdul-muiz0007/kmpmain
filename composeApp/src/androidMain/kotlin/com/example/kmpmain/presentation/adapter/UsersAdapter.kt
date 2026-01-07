package com.example.kmpmain.presentation.adapter

import android.R
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.kmpmain.databinding.ItemRecentLeadsBinding
import com.example.kmpmain.databinding.ItemUserBinding
import com.example.kmpmain.domain.model.User

class UsersAdapter(val onRoleChanged: (String, String?, String?) -> Unit) : RecyclerView.Adapter<UsersAdapter.MyHolder>() {

    private var allUsers: List<User> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemUserBinding.inflate(inflater, parent, false)
        return MyHolder(binding)
    }

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        val context = holder.itemView.context
        val item = allUsers[position]
        holder.binding.apply {
            tvUserName.text = item.name
            tvUserEmail.text = item.email

            val roles = listOf("admin", "sales", "manager")

            val roleAdapter = ArrayAdapter(
                context,
                R.layout.simple_spinner_item,
                roles
            )
            roleAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item)
            spinnerRole.adapter = roleAdapter

            val selectedRole = roles.indexOf(item.role)
            if (selectedRole >= 0) {
                spinnerRole.setSelection(selectedRole, false)
            }

            spinnerRole.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        parent: AdapterView<*>,
                        view: View?,
                        pos: Int,
                        id: Long
                    ) {
                        val selectedRole = roles[pos]

                        if (selectedRole != item.role) {
                            item.id?.let { onRoleChanged(it, selectedRole, null) }
                        }
                    }

                    override fun onNothingSelected(parent: AdapterView<*>) {}
                }

            val managers = allUsers.filter { it.role == "manager" }

            val managerAdapter = ArrayAdapter(
                context,
                R.layout.simple_spinner_item,
                managers.map { it.name }
            )
            managerAdapter.setDropDownViewResource(R.layout.simple_spinner_dropdown_item)
            spinnerManager.adapter = managerAdapter

            val selectedManager = managers.indexOf(managers.find { it.manager == item.manager })
            if (selectedManager >= 0) {
                spinnerManager.setSelection(selectedManager, false)
            }

            spinnerManager.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(
                        parent: AdapterView<*>,
                        view: View?,
                        pos: Int,
                        id: Long
                    ) {
                        val selectedManager = managers[pos]

                        if (selectedManager.manager != item.manager) {
                            item.id?.let { onRoleChanged(it, null, selectedManager.manager) }
                        }
                    }

                    override fun onNothingSelected(parent: AdapterView<*>) {}
                }
        }
    }

    fun update(list: List<User>) {
        allUsers = list
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = allUsers.size

    class MyHolder(val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root)
}