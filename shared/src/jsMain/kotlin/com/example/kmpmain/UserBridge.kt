package com.example.kmpmain

import com.example.kmpmain.data.repository.LeadsRepositoryImpl
import com.example.kmpmain.data.repository.UserRepositoryImpl
import com.example.kmpmain.data.source.cache.UserCache
import com.example.kmpmain.domain.model.Lead
import com.example.kmpmain.domain.model.User
import com.example.kmpmain.domain.model.wrapper.Resource
import com.example.kmpmain.domain.usecase.AddLeadUseCase
import com.example.kmpmain.domain.usecase.DeleteLeadUseCase
import com.example.kmpmain.domain.usecase.GetAllUsersUseCase
import com.example.kmpmain.domain.usecase.GetLeadByIDUseCase
import com.example.kmpmain.domain.usecase.GetLeadsUseCase
import com.example.kmpmain.domain.usecase.GetUserUseCase
import com.example.kmpmain.domain.usecase.RegisterUserUseCase
import com.example.kmpmain.domain.usecase.UpdateLeadUseCase
import com.example.kmpmain.domain.usecase.UpdateUserUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.promise
import kotlin.js.Promise

@OptIn(ExperimentalJsExport::class)
@JsExport
object UserBridge {

    private val scope =
        CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val userUseCase = GetUserUseCase(UserRepositoryImpl())
    private val registerUserUseCase = RegisterUserUseCase(UserRepositoryImpl())
    private val getLeadsUseCase = GetLeadsUseCase(LeadsRepositoryImpl())
    private val getAllUsersUseCase = GetAllUsersUseCase(UserRepositoryImpl())
    private val getLeadByIDUseCase = GetLeadByIDUseCase(LeadsRepositoryImpl())
    private val deleteLeadUseCase = DeleteLeadUseCase(LeadsRepositoryImpl())
    private val addLeadUseCase = AddLeadUseCase(LeadsRepositoryImpl())
    private val updateLeadUseCase = UpdateLeadUseCase(LeadsRepositoryImpl())
    private val updateUserUseCase = UpdateUserUseCase(UserRepositoryImpl())

    fun getUser(email: String, password: String): Promise<Resource<User>> =
        scope.promise {
            userUseCase.execute(email, password, true)
        }

    fun registerUser(user: User): Promise<Resource<Boolean>> =
        scope.promise {
            registerUserUseCase.execute(user, true)
        }

    fun deleteLead(id: String): Promise<Resource<Boolean>> =
        scope.promise {
            deleteLeadUseCase.execute(id, true)
        }

    fun getLeads(): Promise<Resource<List<Lead>>> =
        scope.promise {
            getLeadsUseCase.execute(true)
        }

    fun getUsers(): Promise<Resource<List<User>>> =
        scope.promise {
            getAllUsersUseCase.execute(true)
        }

    fun getLeadByID(id: String): Promise<Resource<Lead>> =
        scope.promise {
            getLeadByIDUseCase.execute(id, true)
        }

    fun addLead(lead: Lead): Promise<Resource<Boolean>> =
        scope.promise {
            addLeadUseCase.execute(lead, true)
        }

    fun updateLead(id: String, status: String): Promise<Resource<Boolean>> =
        scope.promise {
            updateLeadUseCase.execute(id, status, true)
        }

    fun updateUser(id: String, role: String?, manager: String?): Promise<Resource<Boolean>> =
        scope.promise {
            updateUserUseCase.execute(id, role, manager, true)
        }

    fun getToken(): String? {
        return UserCache.getToken()
    }

}