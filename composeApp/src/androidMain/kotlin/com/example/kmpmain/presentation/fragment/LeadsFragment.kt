package com.example.kmpmain.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.core.view.isNotEmpty
import com.example.kmpmain.R
import com.example.kmpmain.databinding.FragmentLeadsBinding
import com.example.kmpmain.presentation.adapter.HomeAdapter
import com.example.kmpmain.presentation.fragment.blueprint.DashFragment
import com.example.kmpmain.presentation.util.ThrowableMapper.recover
import com.example.kmpmain.presentation.viewmodel.LeadsViewModel

class LeadsFragment : DashFragment() {

    private val binding by lazy { FragmentLeadsBinding.inflate(layoutInflater) }

    private val viewModel = LeadsViewModel()

    private lateinit var adapter: HomeAdapter

    private var currentFilter: String = "All"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        addObservers { initUi() }
    }

    private fun initUi() {
        binding.leadsFilterMessage.text = "All Leads"
        adapter = HomeAdapter()
        binding.leadsRv.adapter = adapter
        viewModel.getLeads()
        binding.leadsFilterBtn.setOnClickListener {
            val menu = PopupMenu(requireContext(), it)
            menu.menuInflater.inflate(R.menu.funds_filter, menu.menu)
            menu.setOnMenuItemClickListener { item ->
                val filter = when (item.itemId) {
                    R.id.leads_all -> "All"
                    R.id.leads_new -> "New"
                    R.id.leads_contacted -> "Contacted"
                    R.id.leads_qualified -> "Qualified"
                    R.id.leads_won -> "Won"
                    else -> "Lost"
                }
                currentFilter = filter
                binding.leadsFilterMessage.text =
                    ("${item.title} " + "Leads")
                adapter.filterByStatus(currentFilter)
                return@setOnMenuItemClickListener true
            }
            menu.show()
        }
    }

    private fun addObservers(callback: () -> Unit) {
        viewModel.leads.observe(viewLifecycleOwner) { leads ->
            adapter.update(leads)
        }
        viewModel.exception.observe(viewLifecycleOwner) { exception ->
            exception.recover(this.requireContext())
        }
        callback()
    }

    override fun revertToInitialState() {
        if (binding.leadsRv.isNotEmpty())
            binding.leadsRv.smoothScrollToPosition(0)
    }

    override fun onHiddenChanged(hidden: Boolean) {
        super.onHiddenChanged(hidden)
        if (!hidden) {
            viewModel.getLeads()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getLeads()
    }

}