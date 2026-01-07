package com.example.kmpmain.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kmpmain.data.repository.LeadsRepositoryImpl
import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.usecase.DeleteLeadUseCase
import com.example.kmpmain.domain.usecase.GetLeadByIDUseCase
import com.example.kmpmain.domain.usecase.GetLeadsUseCase
import com.example.kmpmain.domain.usecase.UpdateLeadUseCase
import com.example.kmpmain.presentation.util.ThrowableMapper.toAppException
import com.example.kmpmain.util.AppException
import kotlinx.coroutines.launch

class LeadsViewModel : ViewModel() {

    private val _leads = MutableLiveData<List<Lead>>()
    val leads: LiveData<List<Lead>> = _leads
    private val _leadDetails = MutableLiveData<Lead>()
    val leadDetails: LiveData<Lead> = _leadDetails
    private val _leadStatus = MutableLiveData<Boolean>()
    val leadStatus: LiveData<Boolean> = _leadStatus
    private val _loaded = MutableLiveData<Unit>()
    val loaded: LiveData<Unit> = _loaded
    private val _exception = MutableLiveData<AppException>()
    val exception: LiveData<AppException> = _exception

    private val getLeadsUseCase = GetLeadsUseCase(LeadsRepositoryImpl())
    private val getLeadByIDUseCase = GetLeadByIDUseCase(LeadsRepositoryImpl())
    private val updateLeadUseCase = UpdateLeadUseCase(LeadsRepositoryImpl())
    private val deleteLeadUseCase = DeleteLeadUseCase(LeadsRepositoryImpl())

    fun getLeads() {
        viewModelScope.launch {
            getLeadsUseCase.execute(false)
                .onSuccess { _leads.value = it }
                .onFail { _exception.value = it.toAppException() }
        }
    }

    fun getLeadDetail(leadId: String) {
        viewModelScope.launch {
            getLeadByIDUseCase.execute(leadId, false)
                .onSuccess { _leadDetails.value = it }
                .onFail { _exception.value = it.toAppException() }
        }
    }

    fun updateLead(leadId: String, status: String) {
        viewModelScope.launch {
            updateLeadUseCase.execute(leadId, status, false)
                .onSuccess { _leadStatus.value = it }
                .onFail { _exception.value = it.toAppException() }
        }
    }

    fun deleteLead(leadId: String) {
        viewModelScope.launch {
            deleteLeadUseCase.execute(leadId, false)
            .onSuccess { _leadStatus.value = it }
            .onFail { _exception.value = it.toAppException() }
        }
    }

}