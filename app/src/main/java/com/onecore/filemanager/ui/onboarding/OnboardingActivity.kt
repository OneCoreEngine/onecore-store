package com.onecore.filemanager.ui.onboarding

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.onecore.filemanager.databinding.ActivityOnboardingBinding
import com.onecore.filemanager.ui.MainActivity

class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvSubtitle.text = when {
            Build.VERSION.SDK_INT >= 35 -> "Android 15+ detected. SAF folder selection required for /data and /obb."
            Build.VERSION.SDK_INT >= 30 -> "Android 11-14 detected. Manage External Storage required for best compatibility."
            else -> "Android 7-10 detected. Direct file access path enabled."
        }

        binding.btnStart.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
