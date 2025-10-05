package com.example.raceme

import androidx.annotation.DrawableRes

data class Achievement(
    val title: String,
    val description: String,
    @DrawableRes val icon: Int,
    val isUnlocked: Boolean
)
