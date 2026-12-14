package com.example.stressapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.stressapp.databinding.ActivityDictionaryBinding
import com.example.stressapp.databinding.ItemWordBinding

class DictionaryActivity : AppCompatActivity() {

    private var _binding: ActivityDictionaryBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDictionaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Words.list.forEach { word ->
            val item = ItemWordBinding.inflate(LayoutInflater.from(this), binding.listContainer, false)
            item.wordText.text = stressedWord(word)
            item.exampleText.text = getString(R.string.example, word.example)

            item.root.setOnClickListener {
                item.exampleText.visibility =
                    if (item.exampleText.visibility == View.VISIBLE) View.GONE else View.VISIBLE
            }

            binding.listContainer.addView(item.root)
        }

        binding.backButton.setOnClickListener { finish() }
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