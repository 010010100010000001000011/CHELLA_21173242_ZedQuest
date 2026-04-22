package com.example.zedquest

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zedquest.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWelcomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Start logo fade-in animation
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.ivAppLogo.startAnimation(fadeIn)

        // Show options after a delay to match your design
        binding.root.postDelayed({
            binding.btnKnowitProveitCard.visibility = View.VISIBLE
            binding.btnExitCard.visibility = View.VISIBLE
            
            binding.btnKnowitProveitCard.startAnimation(fadeIn)
            binding.btnExitCard.startAnimation(fadeIn)
        }, 1500) 

        setupButtons()
    }

    private fun setupButtons() {
        binding.btnKnowitProveitCard.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding.btnExitCard.setOnClickListener {
            finishAffinity()
        }
    }
}
