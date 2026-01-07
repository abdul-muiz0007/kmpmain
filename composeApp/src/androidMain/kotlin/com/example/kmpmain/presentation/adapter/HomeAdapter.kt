package com.example.kmpmain.presentation.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat.startActivity
import androidx.recyclerview.widget.RecyclerView
import com.example.kmpmain.databinding.ItemRecentLeadsBinding
import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.model.User
import com.example.kmpmain.presentation.activity.LeadDetailsActivity

class HomeAdapter : RecyclerView.Adapter<HomeAdapter.MyHolder>() {

    private var allLeads: List<Lead> = emptyList()
    private var recentLeads: List<Lead> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemRecentLeadsBinding.inflate(inflater, parent, false)
        return MyHolder(binding)
    }

    override fun onBindViewHolder(holder: MyHolder, position: Int) {
        val context = holder.itemView.context
        val item = recentLeads[position]
        holder.binding.apply {
            leadName.text = item.name
            leadStatus.text = item.status
            leadDate.text = item.contactDate
        }
        holder.itemView.setOnClickListener {
            Intent(context, LeadDetailsActivity::class.java).apply {
                putExtra("leadId", item.id)
                startActivity(context, this@apply, null)
            }
        }
    }

    fun update(list: List<Lead>) {
        allLeads = list
        recentLeads = list
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int = recentLeads.size

    fun filterByStatus(status: String) {
        recentLeads = if (status.isBlank() || status == "All") {
            allLeads
        } else {
            allLeads.filter { it.status.equals(status, ignoreCase = true) }
        }
        notifyDataSetChanged()
    }

    class MyHolder(val binding: ItemRecentLeadsBinding) : RecyclerView.ViewHolder(binding.root)
}