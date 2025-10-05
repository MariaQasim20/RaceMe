package com.example.raceme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RaceMeHomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_race_me_home)

        // Find buttons
        val btnStartRace = findViewById<Button>(R.id.btnStartRace)
        val btnChallenges = findViewById<Button>(R.id.btnChallenges)
        val btnGuidedRuns = findViewById<Button>(R.id.btnGuidedRuns)
        val btnProgress = findViewById<Button>(R.id.btnProgress)
        val btnQuotes = findViewById<Button>(R.id.btnQuotes)
        val btnPlanner = findViewById<Button>(R.id.btnPlanner)
        val btnClubs = findViewById<Button>(R.id.btnClubs)
        val btnEmergency = findViewById<Button>(R.id.btnEmergency)
        val btnAchievements = findViewById<Button>(R.id.btnAchievements)
        val btnProfile = findViewById<Button>(R.id.btnProfile)

        // --- Set click listeners ---

        // Keep this Toast for now, or change it to start another activity
        btnStartRace.setOnClickListener { Toast.makeText(this, "Start Race Clicked", Toast.LENGTH_SHORT).show() }

        // UPDATED: Start ChallengesActivity on click
        btnChallenges.setOnClickListener {
            val intent = Intent(this, ChallengesActivity::class.java)
            startActivity(intent)
        }

        btnGuidedRuns.setOnClickListener { Toast.makeText(this, "Guided Runs Clicked", Toast.LENGTH_SHORT).show() }
        btnProgress.setOnClickListener { Toast.makeText(this, "Progress Clicked", Toast.LENGTH_SHORT).show() }
        btnQuotes.setOnClickListener { Toast.makeText(this, "Quotes Clicked", Toast.LENGTH_SHORT).show() }
        btnPlanner.setOnClickListener { Toast.makeText(this, "Planner Clicked", Toast.LENGTH_SHORT).show() }
        btnClubs.setOnClickListener { Toast.makeText(this, "Clubs Clicked", Toast.LENGTH_SHORT).show() }
        btnEmergency.setOnClickListener { Toast.makeText(this, "Emergency Clicked", Toast.LENGTH_SHORT).show() }

        // UPDATED: Start AchievementsActivity on click
        btnAchievements.setOnClickListener {
            val intent = Intent(this, AchievementsActivity::class.java)
            startActivity(intent)
        }

        btnProfile.setOnClickListener { Toast.makeText(this, "Profile Clicked", Toast.LENGTH_SHORT).show() }
    }
}

