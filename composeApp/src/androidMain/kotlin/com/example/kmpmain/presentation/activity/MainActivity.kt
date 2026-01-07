package com.example.kmpmain.presentation.activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.kmpmain.presentation.activity.DashboardActivity
import com.example.kmpmain.presentation.viewmodel.MainViewModel
import com.example.kmpmain.presentation.util.ThrowableMapper.recover
import com.example.kmpmain.databinding.ActivityMainBinding
import com.example.kmpmain.domain.model.User

class MainActivity : AppCompatActivity() {

    val binding by lazy { ActivityMainBinding.inflate(layoutInflater) }

    private val viewModel = MainViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()

        addObservers { initUi() }

    }

    private fun addObservers(callback: () -> Unit) {
        viewModel.user.observe(this) { user ->
            Log.i("User", user.toString())
            Intent(this, DashboardActivity::class.java).apply {
                startActivity(this)
            }
        }
        viewModel.userRegistered.observe(this) {
            if (it) {
                Toast.makeText(this, "User registered successfully", Toast.LENGTH_SHORT).show()
                binding.viewFlipper.showNext()
                binding.registerText.text =
                    if (binding.viewFlipper.displayedChild != 0)
                        "Already have an account? Login"
                    else
                        "Don't have an account ? Register"
            }
        }
        viewModel.exception.observe(this) {
            it.recover(this)
        }
        callback()
    }

    private fun initUi() {
        binding.loginButton.setOnClickListener {
            viewModel.login(binding.email.text.toString(), binding.password.text.toString())
        }
        binding.registerButton.setOnClickListener {
            viewModel.register(
                User(
                    null,
                    binding.name.text.toString(),
                    binding.registerEmail.text.toString(),
                    binding.registerPassword.text.toString(),
                    binding.roleDropdown.text.toString().lowercase(),
                    null
                )
            )
        }
        binding.registerText.setOnClickListener {
            binding.viewFlipper.showNext()
            binding.registerText.text =
                if (binding.viewFlipper.displayedChild != 0)
                    "Already have an account? Login"
                else
                    "Don't have an account ? Register"
        }
    }

}