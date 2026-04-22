package com.example.zedquest

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.zedquest.adapters.CategoryAdapter
import com.example.zedquest.databinding.ActivityMainBinding
import com.example.zedquest.models.Category

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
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

        setupCategoryRecyclerView()
    }

    private fun setupCategoryRecyclerView() {
        val categories = Category.values()
        val adapter = CategoryAdapter(categories) { category ->
            val intent = Intent(this, DifficultyActivity::class.java).apply {
                putExtra(DifficultyActivity.EXTRA_CATEGORY_ORDINAL, category.ordinal)
            }
            startActivity(intent)
        }

        binding.rvCategories.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            this.adapter = adapter
        }
    }
}
