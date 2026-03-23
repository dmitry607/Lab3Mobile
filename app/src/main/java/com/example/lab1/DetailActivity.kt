package com.example.lab1

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        setupToolbar()
        displayTipDetails()
    }

    private fun setupToolbar() {
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun displayTipDetails() {
        val day = intent.getIntExtra("day", 1)
        val title = intent.getStringExtra("title") ?: ""
        val fullDescription = intent.getStringExtra("full_description") ?: ""
        val imageRes = intent.getIntExtra("image_res", R.drawable.exercise_1)

        findViewById<TextView>(R.id.tv_detail_day).text = "Day $day"
        findViewById<TextView>(R.id.tv_detail_title).text = title
        findViewById<TextView>(R.id.tv_detail_description).text = fullDescription
        findViewById<ImageView>(R.id.iv_detail_image).setImageResource(imageRes)

        supportActionBar?.title = "Day $day"
    }
}