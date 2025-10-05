package com.example.raceme

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChallengesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_challenges)

        val rvChallenges = findViewById<RecyclerView>(R.id.rvChallenges)

        // A complete list of all the challenges you mentioned
        val challengeList = listOf(
            Challenge(
                title = "Run 5K Challenge",
                description = "Encourages new users to hit their first running milestone.",
                reward = "Reward: Bronze badge + 50 XP points.",
                currentProgress = 3, // Sample progress
                goal = 5,
                icon = R.drawable.ic_challenge_run // Use your icon
            ),
            Challenge(
                title = "7-Day Streak",
                description = "Builds discipline and routine through regular training.",
                reward = "Reward: Consistency Badge + 150 XP.",
                currentProgress = 4, // Sample progress
                goal = 7,
                icon = R.drawable.ic_challenge_streak // Use your icon
            ),
            Challenge(
                title = "Beat Your Best",
                description = "Encourages progress tracking and self-competition.",
                reward = "Reward: Silver Speedster Badge.",
                currentProgress = 0, // 0 for not yet, 1 for completed
                goal = 1,
                icon = R.drawable.ic_challenge_speed // Use your icon
            ),
            Challenge(
                title = "Weekend Warrior",
                description = "Tests long-term endurance and weekend consistency.",
                reward = "Reward: Gold Endurance Badge.",
                currentProgress = 1, // Sample progress
                goal = 4, // 4 weekends in a month
                icon = R.drawable.ic_challenge_run // Use your icon
            ),
            Challenge(
                title = "Run with a Friend",
                description = "Promotes community participation through group runs.",
                reward = "Reward: Social Star Badge.",
                currentProgress = 0,
                goal = 1,
                icon = R.drawable.ic_challenge_social // Use your icon
            )
        )

        val adapter = ChallengeAdapter(challengeList)
        rvChallenges.adapter = adapter
        rvChallenges.layoutManager = LinearLayoutManager(this)
    }
}

