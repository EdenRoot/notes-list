package com.example.noteslist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.noteslist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val text1 = binding.textView
        val button1 = binding.button
        var isButton1Click = false

        button1.setOnClickListener {
            isButton1Click = !isButton1Click
            if (isButton1Click) {
                button1.text = getString(R.string.main_button_question)
                text1.text = getString(R.string.main_usage_viewbinding_Instead_findviewbyid)
            } else {
                button1.text = getString(R.string.main_button_click_me)
                text1.text = getString(R.string.main_hello_world)
            }
        }
    }
}