package com.example.kmpmain.presentation.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kmpmain.R
import com.example.kmpmain.databinding.ActivityLeadDetailsBinding
import com.example.kmpmain.presentation.util.ThrowableMapper.recover
import com.example.kmpmain.presentation.viewmodel.LeadsViewModel

class LeadDetailsActivity: AppCompatActivity() {

    val binding by lazy { ActivityLeadDetailsBinding.inflate(layoutInflater) }
    private val leadID by lazy { intent.getStringExtra("leadId") }

    private val viewModel = LeadsViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        setContentView(binding.root)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()

        addObservers { initUi() }

    }

    private fun addObservers(callback: () -> Unit) {
        viewModel.leadDetails.observe(this) { lead ->
            binding.apply {
                leadsTitle.text = lead.name
                leadsStatus.text = lead.status
                leadsCompany.text = lead.company
                leadsAssignedTo.text = lead.assignedTo
                leadsContactedTime.text = lead.contactDate
            }
        }
        viewModel.leadStatus.observe(this) { leadStatus ->
            if (leadStatus)
                finish()
        }
        viewModel.exception.observe(this) {
            it.recover(this)
        }
        callback()
    }

    private fun initUi() {
        leadID?.let { viewModel.getLeadDetail(it) }
        binding.updateLead.setOnClickListener {
            leadID?.let { leadId -> viewModel.updateLead(leadId, binding.selectStatus.text.toString()) }
        }
        binding.deleteLead.setOnClickListener {
            leadID?.let { leadId -> viewModel.deleteLead(leadId) }
        }
    }

}