package com.example.smarthabitanalizer.model

import androidx.annotation.DrawableRes

data class Habit(
    val nama: String,
    val deskripsi: String,
    val durasi: String,
    @DrawableRes val imageRes: Int
)