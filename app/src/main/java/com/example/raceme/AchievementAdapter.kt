package com.example.raceme.ui.achievements

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.raceme.R
import com.example.raceme.databinding.ItemAchievementBinding

// ✅ Create your own Achievement model instead of using Google API
data class Achievement(
    val name: String,
    val imageUrl: String?,
    val isUnlocked: Boolean
)

class AchievementAdapter(private val achievements: List<Achievement>) :
    RecyclerView.Adapter<AchievementAdapter.AchievementViewHolder>() {

    inner class AchievementViewHolder(private val binding: ItemAchievementBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(achievement: Achievement) {
            binding.achievementTitle.text = achievement.name

            Glide.with(binding.root.context)
                .load(achievement.imageUrl ?: R.drawable.ic_launcher_background)
                .placeholder(R.drawable.ic_launcher_background)
                .into(binding.achievementIcon)

            // Dim locked achievements for a nice visual effect
            binding.root.alpha = if (achievement.isUnlocked) 1.0f else 0.5f
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AchievementViewHolder {
        val binding = ItemAchievementBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AchievementViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AchievementViewHolder, position: Int) {
        holder.bind(achievements[position])
    }

    override fun getItemCount(): Int = achievements.size
}
