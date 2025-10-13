package com.example.raceme

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.raceme.databinding.ActivityAchievementsBinding
import com.example.raceme.ui.achievements.Achievement
import com.example.raceme.ui.achievements.AchievementAdapter

class AchievementsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAchievementsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAchievementsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Example Achievements List (you can replace these later)
        val achievements = listOf(

            Achievement("Test Achievement", "Placeholder to test layout", true)

          //  Achievement("First Run", null, true),
           // Achievement("Speedster", null, true),
          //  Achievement("Consistency King", null, false),
          //  Achievement("Early Bird", null, false),
          //  Achievement("Marathon Finisher", null, false),
          //  Achievement("Social Runner", null, true),
          //  Achievement("Safety First", null, false)
        )

        val adapter = AchievementAdapter(achievements)
        binding.rvAchievements.layoutManager = LinearLayoutManager(this)
        binding.rvAchievements.adapter = adapter
    }
}

// package com.example.raceme

// import android.os.Bundle
//import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.GridLayoutManager
//import com.example.raceme.databinding.ActivityAchievementsBinding

//class AchievementsActivity : AppCompatActivity() {

  //  private lateinit var binding: ActivityAchievementsBinding

   // override fun onCreate(savedInstanceState: Bundle?) {
    //    super.onCreate(savedInstanceState)
    //    binding = ActivityAchievementsBinding.inflate(layoutInflater)
    //    setContentView(binding.root)

        // Use your project's 'Achievement' data class
       // val achievementList = listOf(
        //    Achievement( // Changed to use your local Achievement class
            //    title = "First Run",
            //    description = "Awarded after completing your first logged run.",
             //   icon = R.drawable.ic_badge_first_run,
            //    isUnlocked = true
        //    ),
         //   Achievement( // Changed
         //       title = "Speedster",
         //       description = "Earned by completing a 5K in under 25 minutes.",
          //      icon = R.drawable.ic_badge_speedster,
            //    isUnlocked = false
           // ),
           // Achievement( // Changed
           //     title = "Consistency Champ",
           //     description = "Run for 30 consecutive days without skipping.",
          //      icon = R.drawable.ic_badge_consistency,
           //     isUnlocked = false
           // ),
          //  Achievement( // Changed
            //    title = "Early Bird",
            //    description = "Logged three or more morning runs before 7 AM in a week.",
            //    icon = R.drawable.ic_badge_early_bird,
            //    isUnlocked = true
          //  ),
         //   Achievement( // Changed
         //       title = "Marathon Master",
         //       description = "Completed a total of 42.195 km across any number of runs.",
         //       icon = R.drawable.ic_badge_marathon,
            //    isUnlocked = false
        //    ),
         //   Achievement( // Changed
         //       title = "Social Runner",
        //        description = "Joined or created a club and completed at least one group challenge.",
        //        icon = R.drawable.ic_badge_social,
        //        isUnlocked = false
        //    ),
        //    Achievement( // Changed
         //       title = "Safety First",
          //      description = "Activated emergency tracking at least once during a race.",
          //      icon = R.drawable.ic_badge_safety,
         //       isUnlocked = true
        //    )
       // )

        // Your adapter should also expect a list of your new Achievement class
     //   val adapter = AchievementAdapter(achievementList)
     //   binding.rvAchievements.adapter = adapter
    //    binding.rvAchievements.layoutManager = GridLayoutManager(this, 3)
  //  }
// }


