package com.example.kmpmain.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kmpmain.data.repository.UserRepositoryImpl
import com.example.kmpmain.domain.model.User
import com.example.kmpmain.domain.usecase.GetAllUsersUseCase
import com.example.kmpmain.domain.usecase.GetUserUseCase
import com.example.kmpmain.domain.usecase.RegisterUserUseCase
import com.example.kmpmain.domain.usecase.UpdateUserUseCase
import com.example.kmpmain.presentation.util.ThrowableMapper.toAppException
import com.example.kmpmain.util.AppException
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _user = MutableLiveData<User>()
    val user: LiveData<User?> = _user
    private val _allUsers = MutableLiveData<List<User>>()
    val allUsers: LiveData<List<User>> = _allUsers
    private val _userStatus = MutableLiveData<Boolean>()
    val userStatus: LiveData<Boolean> = _userStatus
    private val _userRegistered = MutableLiveData<Boolean>()
    val userRegistered: LiveData<Boolean> = _userRegistered
    private val _loaded = MutableLiveData<Unit>()
    val loaded: LiveData<Unit> = _loaded
    private val _exception = MutableLiveData<AppException>()
    val exception: LiveData<AppException> = _exception

    private val getUserUseCase = GetUserUseCase(UserRepositoryImpl())
    private val registerUserUseCase = RegisterUserUseCase(UserRepositoryImpl())
    private val getAllUsers = GetAllUsersUseCase(UserRepositoryImpl())
    private val updateUserUseCase = UpdateUserUseCase(UserRepositoryImpl())

    fun login(email: String, password: String) {
        viewModelScope.launch {
            getUserUseCase.execute(email, password, false)
                .onSuccess { _user.value = it }
                .onFail { _exception.value = it.toAppException() }
        }
    }

    fun register(user: User) {
        viewModelScope.launch {
            registerUserUseCase.execute(user, false)
                .onSuccess { _userRegistered.value = true }
                .onFail { _exception.value = it.toAppException() }
        }
    }

    fun getAllUsers() {
        viewModelScope.launch {
            getAllUsers.execute(false)
                .onSuccess { _allUsers.value = it }
                .onFail { _exception.value = it.toAppException() }
        }
    }

    fun updateUser(id: String, role: String?, manager: String?) {
        viewModelScope.launch {
            updateUserUseCase.execute(id, role, manager, false)
                .onSuccess { _userStatus.value = it }
                .onFail { _exception.value = it.toAppException() }
        }
    }

}