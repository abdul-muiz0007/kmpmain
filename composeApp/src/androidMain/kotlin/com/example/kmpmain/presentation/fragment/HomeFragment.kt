package com.example.kmpmain.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isNotEmpty
import com.example.kmpmain.databinding.FragmentHomeBinding
import com.example.kmpmain.presentation.adapter.HomeAdapter
import com.example.kmpmain.presentation.fragment.blueprint.DashFragment
import com.example.kmpmain.presentation.util.ThrowableMapper.recover
import com.example.kmpmain.presentation.viewmodel.LeadsViewModel

class HomeFragment : DashFragment() {

    private val binding by lazy { FragmentHomeBinding.inflate(layoutInflater) }

    private val viewModel = LeadsViewModel()

    private lateinit var adapter: HomeAdapter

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
        adapter = HomeAdapter()
        binding.homeRv.adapter = adapter
        viewModel.getLeads()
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
        if (binding.homeRv.isNotEmpty())
            binding.homeRv.smoothScrollToPosition(0)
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