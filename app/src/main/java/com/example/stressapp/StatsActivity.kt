package com.example.stressapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.stressapp.databinding.ActivityStatsBinding

class StatsActivity : AppCompatActivity() {

    private var _binding: ActivityStatsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityStatsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val total = Words.totalCorrect + Words.totalWrong
        val accuracy = if (total > 0) Words.totalCorrect * 100 / total else 0

        binding.correctText.text = getString(R.string.stats_correct, Words.totalCorrect)
        binding.wrongText.text = getString(R.string.stats_wrong, Words.totalWrong)
        binding.accuracyText.text = getString(R.string.stats_accuracy, accuracy)
        binding.learnedText.text = getString(R.string.stats_learned, Words.learnedWords)

        binding.backButton.setOnClickListener { finish() }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}