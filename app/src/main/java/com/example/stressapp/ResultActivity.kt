package com.example.stressapp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.stressapp.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private var _binding: ActivityResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val correct = intent.getIntExtra("correct", 0)
        val total = intent.getIntExtra("total", 10)
        val mistakes = intent.getStringArrayListExtra("mistakes") ?: arrayListOf()
        val accuracy = if (total > 0) correct * 100 / total else 0

        binding.scoreText.text = getString(R.string.result_score, correct, total)
        binding.accuracyText.text = getString(R.string.result_accuracy, accuracy)

        if (mistakes.isEmpty()) {
            val tv = TextView(this)
            tv.text = getString(R.string.no_mistakes)
            tv.setTextColor(ContextCompat.getColor(this, R.color.green))
            tv.textSize = 16f
            binding.mistakesContainer.addView(tv)
        } else {
            mistakes.forEach { mistake ->
                val word = Words.list.first { it.text == mistake }
                val tv = TextView(this)
                tv.text = stressedWord(word)
                tv.setTextColor(ContextCompat.getColor(this, R.color.red))
                tv.textSize = 16f
                tv.setPadding(0, 8, 0, 8)
                binding.mistakesContainer.addView(tv)
            }
        }

        binding.repeatButton.setOnClickListener {
            startActivity(Intent(this, TrainingActivity::class.java))
            finish()
        }
        binding.mainButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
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