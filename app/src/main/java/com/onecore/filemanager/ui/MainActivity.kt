package com.onecore.filemanager.ui

import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.onecore.filemanager.databinding.ActivityMainBinding
import com.onecore.filemanager.ui.files.FilesFragment
import com.onecore.filemanager.ui.home.HomeFragment
import com.onecore.filemanager.ui.settings.SettingsFragment
import com.onecore.filemanager.ui.storage.StorageFragment
import com.onecore.filemanager.ui.tools.ToolsFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var dualPanelMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showFragment(HomeFragment())
        setupBottomNav()
        setupFab()
    }

    private fun setupBottomNav() {
        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                com.onecore.filemanager.R.id.nav_home -> showFragment(HomeFragment())
                com.onecore.filemanager.R.id.nav_files -> showFragment(FilesFragment())
                com.onecore.filemanager.R.id.nav_tools -> showFragment(ToolsFragment())
                com.onecore.filemanager.R.id.nav_storage -> showFragment(StorageFragment())
                com.onecore.filemanager.R.id.nav_settings -> showFragment(SettingsFragment())
                else -> false
            }
        }
    }

    private fun setupFab() {
        binding.fabAction.setOnClickListener {
            if (dualPanelMode) {
                // Swap panels placeholder
                hapticPulse()
            } else {
                // Create folder placeholder
                hapticPulse()
            }
        }
    }

    private fun showFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)
            .replace(binding.navHostContainer.id, fragment)
            .commit()
        return true
    }

    private fun hapticPulse() {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        vibrator.vibrate(VibrationEffect.createOneShot(35, VibrationEffect.DEFAULT_AMPLITUDE))
    }
}
