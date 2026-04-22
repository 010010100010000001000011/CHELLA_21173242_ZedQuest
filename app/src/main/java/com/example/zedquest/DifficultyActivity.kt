package com.example.zedquest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zedquest.databinding.ActivityDifficultyBinding
import com.example.zedquest.models.Category
import com.example.zedquest.models.Difficulty

class DifficultyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDifficultyBinding
    private lateinit var selectedCategory: Category

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDifficultyBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Get the category passed from MainActivity
        val categoryOrdinal = intent.getIntExtra(EXTRA_CATEGORY_ORDINAL, 0)
        selectedCategory = Category.values()[categoryOrdinal]

        binding.tvCategoryTitle.text = selectedCategory.displayName

        setupButtons()
    }

    private fun setupButtons() {
        binding.btnEasy.setOnClickListener { startQuiz(Difficulty.EASY) }
        binding.btnMedium.setOnClickListener { startQuiz(Difficulty.MEDIUM) }
        binding.btnHard.setOnClickListener { startQuiz(Difficulty.HARD) }
    }

    private fun startQuiz(difficulty: Difficulty) {
        val intent = Intent(this, QuizActivity::class.java).apply {
            putExtra(EXTRA_CATEGORY_ORDINAL, selectedCategory.ordinal)
            putExtra(QuizActivity.EXTRA_DIFFICULTY_ORDINAL, difficulty.ordinal)
        }
        startActivity(intent)
    }

    companion object {
        const val EXTRA_CATEGORY_ORDINAL = "extra_category_ordinal"
    }
}
