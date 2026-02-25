package com.github.razir.progressexample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.razir.progressexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.openProgressButtons.setOnClickListener {
            startActivity(ProgressButtonsActivity.getStartIntent(this))
        }

        binding.openProgressButtonsJava.setOnClickListener {
            startActivity(com.github.razir.progressexample.java.ProgressButtonsActivity.getStartIntent(this))
        }

        binding.openDrawableButtons.setOnClickListener {
            startActivity(DrawableButtonsActivity.getStartIntent(this))
        }

        binding.openDrawableButtonsJava.setOnClickListener {
            startActivity(com.github.razir.progressexample.java.DrawableButtonsActivity.getStartIntent(this))
        }

        binding.openRecyclerView.setOnClickListener {
            startActivity(RecyclerViewActivity.getStartIntent(this))
        }

        binding.openRecyclerViewJava.setOnClickListener {
            startActivity(com.github.razir.progressexample.java.RecyclerViewActivity.getStartIntent(this))
        }
    }
}
