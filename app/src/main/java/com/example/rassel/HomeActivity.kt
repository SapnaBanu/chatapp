package com.example.rassel

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.rassel.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textView.text = "Welcome to Home!"
    }
}
