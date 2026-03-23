package com.example.lab1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tipsAdapter: TipsAdapter
    private lateinit var tipsList: List<Tip>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupToolbar()
        loadTips()
        setupRecyclerView()
    }

    private fun setupToolbar() {
        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    private fun loadTips() {
        tipsList = listOf(
            Tip(1, getString(R.string.tip_1_title), getString(R.string.tip_1_short),
                getString(R.string.tip_1_full), R.drawable.exercise_1),
            Tip(2, getString(R.string.tip_2_title), getString(R.string.tip_2_short),
                getString(R.string.tip_2_full), R.drawable.exercise_2),
            // Добавьте остальные 28 советов аналогично
            Tip(3, getString(R.string.tip_3_title), getString(R.string.tip_3_short),
                getString(R.string.tip_3_full), R.drawable.exercise_3),
            Tip(4, getString(R.string.tip_4_title), getString(R.string.tip_4_short),
                getString(R.string.tip_4_full), R.drawable.exercise_4),
            Tip(5, getString(R.string.tip_5_title), getString(R.string.tip_5_short),
                getString(R.string.tip_5_full), R.drawable.exercise_5),
            // ... продолжайте до 30
        )
    }

    private fun setupRecyclerView() {
        recyclerView = findViewById(R.id.recyclerView)
        tipsAdapter = TipsAdapter(tipsList, this)
        recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = tipsAdapter
            setHasFixedSize(true)
        }
    }
}