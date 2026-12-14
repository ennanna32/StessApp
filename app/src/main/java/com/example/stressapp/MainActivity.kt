package com.example.stressapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.stressapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.startButton.setOnClickListener {
            startActivity(Intent(this, TrainingActivity::class.java))
        }
        binding.dictionaryButton.setOnClickListener {
            startActivity(Intent(this, DictionaryActivity::class.java))
        }
        binding.statsButton.setOnClickListener {
            startActivity(Intent(this, StatsActivity::class.java))
        }
        binding.infoButton.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}