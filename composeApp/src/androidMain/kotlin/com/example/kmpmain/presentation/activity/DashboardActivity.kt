package com.example.kmpmain.presentation.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kmpmain.R
import com.example.kmpmain.databinding.ActivityDashboardBinding
import com.example.kmpmain.presentation.fragment.HomeFragment
import com.example.kmpmain.presentation.fragment.LeadsFragment
import com.example.kmpmain.presentation.fragment.UsersFragment
import com.example.kmpmain.presentation.fragment.blueprint.DashFragment

class DashboardActivity : AppCompatActivity() {

    companion object {
        private var currentNavPos = 0
        private const val POS = "POS"
    }

    val binding by lazy { ActivityDashboardBinding.inflate(layoutInflater) }

    private val posMap by lazy {
        HashMap<Int, Int>().apply {
            put(R.id.dash_home, 0)
            put(R.id.dash_leads, 1)
            put(R.id.dash_users, 2)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(POS, currentNavPos)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        savedInstanceState?.let {
            currentNavPos = it.getInt(POS)
        }
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()

        addObservers { initUi() }

    }

    private fun initUi() {
        binding.dashBottomNav.apply {
            selectedItemId = menu.getItem(currentNavPos).itemId
        }
        attachListeners()
        addFragments()
    }

    private fun addObservers(callback: () -> Unit) {
        callback()
    }

    private fun attachListeners() {
        binding.dashBottomNav.setOnItemSelectedListener {
            val pos = posMap[it.itemId] ?: return@setOnItemSelectedListener false
            supportFragmentManager.also { fm ->
                fm.findFragmentByTag("$pos")?.let { frag ->
                    fm.findFragmentByTag("$currentNavPos")?.let { currentFrag ->
                        supportFragmentManager.beginTransaction().show(frag).hide(currentFrag)
                            .commit()
                        currentNavPos = pos
                    }
                }
            }
            true
        }
        binding.dashBottomNav.setOnItemReselectedListener {
            val pos = posMap[it.itemId] ?: return@setOnItemReselectedListener
            supportFragmentManager.also { fm ->
                fm.findFragmentByTag("$pos")?.let { frag ->
                    if (frag is DashFragment) frag.revertToInitialState()
                }
            }
        }
        /*binding.navLogout.setOnClickListener {
            getExternalFilesDir(null)?.let { dir ->
                viewModel.signOut(dir)
                LanguageActivity::class.java.show()
                finish()
            }
        }*/
    }

    private fun addFragments() {
        supportFragmentManager.fragments.forEach {
            supportFragmentManager.beginTransaction().remove(it).commit()
        }
        val frags =
            arrayOf(HomeFragment(), LeadsFragment(), UsersFragment())
        frags.forEachIndexed { i, frag ->
            val trans = supportFragmentManager.beginTransaction()
            trans.add(R.id.dash_container, frag, "$i")
            if (i != currentNavPos)
                trans.hide(frag)
            trans.commit()
        }
    }

}