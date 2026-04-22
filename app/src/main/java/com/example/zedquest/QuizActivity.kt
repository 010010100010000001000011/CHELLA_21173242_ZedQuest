package com.example.zedquest

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.zedquest.databinding.ActivityQuizBinding
import com.example.zedquest.models.Category
import com.example.zedquest.models.Difficulty
import com.example.zedquest.models.Question
import com.example.zedquest.repository.QuestionRepository
import com.google.android.material.button.MaterialButton

class QuizActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizBinding
    private var questionList: List<Question> = listOf()
    private var currentQuestionIndex = 0
    private var score = 0
    private var isAnswered = false
    
    private var countDownTimer: CountDownTimer? = null
    private val timerDuration: Long = 10000 // 10 seconds
    private var isPaused = false

    private var streak = 0
    private var pauseCharges = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQuizBinding.inflate(layoutInflater)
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

        val categoryOrdinal = intent.getIntExtra(DifficultyActivity.EXTRA_CATEGORY_ORDINAL, 0)
        val difficultyOrdinal = intent.getIntExtra(EXTRA_DIFFICULTY_ORDINAL, 0)
        
        val category = Category.values()[categoryOrdinal]
        val difficulty = Difficulty.values()[difficultyOrdinal]

        loadQuestions(category, difficulty)
        displayQuestion()

        binding.btnNext.setOnClickListener {
            currentQuestionIndex++
            if (currentQuestionIndex < questionList.size) {
                displayQuestion()
            } else {
                navigateToResults()
            }
        }

        binding.btnPause.setOnClickListener {
            if (pauseCharges > 0 && !isPaused && !isAnswered) {
                isPaused = true
                pauseCharges--
                countDownTimer?.cancel()
                Toast.makeText(this, "Game Paused. $pauseCharges pauses left", Toast.LENGTH_SHORT).show()
                if (pauseCharges == 0) {
                    binding.btnPause.visibility = View.GONE
                }
            }
        }
    }

    private fun loadQuestions(category: Category, difficulty: Difficulty) {
        questionList = QuestionRepository.getQuestions(category, difficulty)
        binding.progressIndicator.max = questionList.size
    }

    private fun displayQuestion() {
        isAnswered = false
        isPaused = false
        val question = questionList[currentQuestionIndex]
        
        binding.tvProgress.text = "Question ${currentQuestionIndex + 1}/${questionList.size}"
        binding.progressIndicator.progress = currentQuestionIndex + 1
        binding.tvQuestionText.text = question.text
        
        binding.cardExplanation.visibility = View.GONE
        binding.btnNext.visibility = View.GONE
        
        // Only show pause button if charges are available
        binding.btnPause.visibility = if (pauseCharges > 0) View.VISIBLE else View.GONE
        
        val options = question.options
        val buttons = listOf(binding.btnOption1, binding.btnOption2, binding.btnOption3, binding.btnOption4)
        
        buttons.forEachIndexed { index, button ->
            button.text = options[index]
            button.isEnabled = true
            button.strokeColor = ContextCompat.getColorStateList(this, R.color.zed_green)
            button.setBackgroundColor(ContextCompat.getColor(this, android.R.color.transparent))
            button.setTextColor(ContextCompat.getColor(this, R.color.text_primary))
            
            button.setOnClickListener {
                if (!isAnswered) {
                    checkAnswer(index, question, button, buttons)
                }
            }
        }

        val slideIn = AnimationUtils.loadAnimation(this, R.anim.slide_in_right)
        binding.cardQuestion.startAnimation(slideIn)
        binding.llOptions.startAnimation(slideIn)
        
        startTimer(question, buttons)
    }

    private fun startTimer(question: Question, buttons: List<MaterialButton>) {
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(timerDuration, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                binding.tvTimer.text = "${millisUntilFinished / 1000}s"
            }

            override fun onFinish() {
                binding.tvTimer.text = "0s"
                if (!isAnswered && !isPaused) {
                    checkAnswer(-1, question, null, buttons)
                }
            }
        }.start()
    }

    private fun checkAnswer(selectedIndex: Int, question: Question, clickedButton: MaterialButton?, allButtons: List<MaterialButton>) {
        isAnswered = true
        countDownTimer?.cancel()
        allButtons.forEach { it.isEnabled = false }
        binding.btnPause.visibility = View.GONE
        
        if (selectedIndex == question.correctAnswerIndex) {
            score++
            streak++
            clickedButton?.setBackgroundColor(ContextCompat.getColor(this, R.color.zed_green))
            clickedButton?.setTextColor(ContextCompat.getColor(this, R.color.white))
            
            if (streak == 5) {
                showGodModeDialog()
            }
        } else {
            streak = 0
            if (clickedButton != null) {
                clickedButton.setBackgroundColor(ContextCompat.getColor(this, R.color.zed_red))
                clickedButton.setTextColor(ContextCompat.getColor(this, R.color.white))
                
                val shake = AnimationUtils.loadAnimation(this, R.anim.shake)
                clickedButton.startAnimation(shake)
            }

            allButtons[question.correctAnswerIndex].setBackgroundColor(ContextCompat.getColor(this, R.color.zed_green))
            allButtons[question.correctAnswerIndex].setTextColor(ContextCompat.getColor(this, R.color.white))
        }
        
        binding.tvExplanation.text = question.explanation
        binding.cardExplanation.visibility = View.VISIBLE
        
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        binding.cardExplanation.startAnimation(fadeIn)
        
        binding.btnNext.visibility = View.VISIBLE
        binding.btnNext.startAnimation(fadeIn)
    }

    private fun showGodModeDialog() {
        AlertDialog.Builder(this)
            .setTitle("You have entered god mode")
            .setMessage("With great power comes great responsibility?")
            .setPositiveButton("Accept") { _, _ ->
                pauseCharges = 2
                binding.btnPause.visibility = View.VISIBLE
                Toast.makeText(this, "Skill unlocked : Time Freeze!", Toast.LENGTH_SHORT).show()
                streak = 0 // Reset streak after reward
            }
            .setNegativeButton("Decline") { _, _ ->
                streak = 0 // Reset streak
            }
            .setCancelable(false)
            .show()
    }

    private fun navigateToResults() {
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra(ResultActivity.EXTRA_SCORE, score)
            putExtra(ResultActivity.EXTRA_TOTAL, questionList.size)
        }
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }

    companion object {
        const val EXTRA_DIFFICULTY_ORDINAL = "extra_difficulty_ordinal"
    }
}
