package com.example.raceme

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChallengeAdapter(private val challenges: List<Challenge>) :
    RecyclerView.Adapter<ChallengeAdapter.ChallengeViewHolder>() {

    class ChallengeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.ivChallengeIcon)
        val title: TextView = itemView.findViewById(R.id.tvChallengeTitle)
        val description: TextView = itemView.findViewById(R.id.tvChallengeDescription)
        val reward: TextView = itemView.findViewById(R.id.tvChallengeReward)
        val progressBar: ProgressBar = itemView.findViewById(R.id.pbChallengeProgress)
        val progressText: TextView = itemView.findViewById(R.id.tvProgressText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChallengeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_challenge, parent, false)
        return ChallengeViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChallengeViewHolder, position: Int) {
        val challenge = challenges[position]

        holder.icon.setImageResource(challenge.icon)
        holder.title.text = challenge.title
        holder.description.text = challenge.description
        holder.reward.text = challenge.reward

        holder.progressBar.max = challenge.goal
        holder.progressBar.progress = challenge.currentProgress

        // Example of a more descriptive progress text
        val progressUnit = when (challenge.title) {
            "7-Day Streak" -> if (challenge.goal == 1) "day" else "days"
            "Weekend Warrior" -> if (challenge.goal == 1) "weekend" else "weekends"
            "Run 5K Challenge" -> "km"
            else -> ""
        }

        holder.progressText.text = "${challenge.currentProgress}/${challenge.goal} $progressUnit"
    }

    override fun getItemCount() = challenges.size
}
