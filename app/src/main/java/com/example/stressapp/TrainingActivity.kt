package com.example.stressapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.stressapp.databinding.ActivityTrainingBinding

class TrainingActivity : AppCompatActivity() {

    private var _binding: ActivityTrainingBinding? = null
    private val binding get() = _binding!!

    private val words = Words.list.shuffled().take(5)
    private var currentIndex = 0
    private var correctCount = 0
    private var answered = false
    private val mistakes = mutableListOf<Word>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityTrainingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.nextButton.setOnClickListener { goNext() }
        showWord()
    }

    private fun showWord() {
        answered = false
        val word = words[currentIndex]
        binding.questionText.text = getString(R.string.question, currentIndex + 1, words.size)
        binding.progressBar.progress = currentIndex
        binding.resultText.visibility = View.GONE
        binding.wordContainer.removeAllViews()

        word.text.forEachIndexed { index, ch ->
            val tv = TextView(this)
            tv.text = ch.toString()
            tv.textSize = 28f
            tv.setTextColor(ContextCompat.getColor(this, R.color.text))
            tv.setBackgroundResource(R.drawable.bg_letter)
            tv.setPadding(20, 20, 20, 20)
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            lp.marginEnd = 8
            tv.layoutParams = lp
            tv.setOnClickListener { onLetterClick(index) }
            binding.wordContainer.addView(tv)
        }
    }

    private fun onLetterClick(index: Int) {
        if (answered) return
        answered = true

        val word = words[currentIndex]
        val container = binding.wordContainer

        if (index == word.stressIndex) {
            val clicked = container.getChildAt(index) as TextView
            clicked.setBackgroundResource(R.drawable.bg_letter_green)
            clicked.setTextColor(ContextCompat.getColor(this, R.color.white))
            correctCount++
            binding.resultText.text = getString(R.string.correct)
            binding.resultText.setBackgroundResource(R.drawable.bg_info_green)
            binding.resultText.setTextColor(ContextCompat.getColor(this, R.color.green))
        } else {
            val clicked = container.getChildAt(index) as TextView
            clicked.setBackgroundResource(R.drawable.bg_letter_red)
            clicked.setTextColor(ContextCompat.getColor(this, R.color.white))

            val correct = container.getChildAt(word.stressIndex) as TextView
            correct.setBackgroundResource(R.drawable.bg_letter_green)
            correct.setTextColor(ContextCompat.getColor(this, R.color.white))

            mistakes.add(word)
            binding.resultText.text = getString(R.string.wrong, stressedWord(word))
            binding.resultText.setBackgroundResource(R.drawable.bg_info_red)
            binding.resultText.setTextColor(ContextCompat.getColor(this, R.color.red))
        }
        binding.resultText.visibility = View.VISIBLE
    }

    private fun goNext() {
        if (!answered) return
        if (currentIndex < words.size - 1) {
            currentIndex++
            showWord()
        } else {

            Words.totalCorrect += correctCount
            Words.totalWrong += mistakes.size
            Words.learnedWords = (Words.learnedWords + correctCount).coerceAtMost(words.size)

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("correct", correctCount)
            intent.putExtra("total", words.size)
            intent.putStringArrayListExtra("mistakes", ArrayList(mistakes.map { it.text }))
            startActivity(intent)
            finish()
        }
    }

    private fun stressedWord(w: Word): String {
        return w.text.substring(0, w.stressIndex) +
                w.text[w.stressIndex].uppercase() +
                w.text.substring(w.stressIndex + 1)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}