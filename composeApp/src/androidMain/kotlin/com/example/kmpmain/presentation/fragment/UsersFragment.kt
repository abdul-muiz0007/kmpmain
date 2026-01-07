package com.example.kmpmain.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isNotEmpty
import com.example.kmpmain.databinding.FragmentUsersBinding
import com.example.kmpmain.presentation.adapter.UsersAdapter
import com.example.kmpmain.presentation.fragment.blueprint.DashFragment
import com.example.kmpmain.presentation.util.ThrowableMapper.recover
import com.example.kmpmain.presentation.viewmodel.MainViewModel

class UsersFragment : DashFragment() {

    private val binding by lazy { FragmentUsersBinding.inflate(layoutInflater) }
    private val viewModel = MainViewModel()
    private lateinit var adapter: UsersAdapter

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
        adapter = UsersAdapter({ id: String, role: String?, manager: String? ->
            viewModel.updateUser(id, role, manager)
        })
        binding.usersRv.adapter = adapter
        viewModel.getAllUsers()
    }

    private fun addObservers(callback: () -> Unit) {
        viewModel.allUsers.observe(viewLifecycleOwner) { users ->
            adapter.update(users)
        }
        viewModel.userStatus.observe(viewLifecycleOwner) { userStatus ->
            if (userStatus)
                viewModel.getAllUsers()
        }
        viewModel.exception.observe(viewLifecycleOwner) { t ->
            t.recover(this.requireContext())
        }
        callback()
    }

    override fun revertToInitialState() {
        if (binding.usersRv.isNotEmpty())
            binding.usersRv.smoothScrollToPosition(0)
    }

    override fun onHiddenChanged(hidden: Boolean) {
        super.onHiddenChanged(hidden)
        if (!hidden)
            viewModel.getAllUsers()
    }

    override fun onResume() {
        super.onResume()
        viewModel.getAllUsers()
    }

}