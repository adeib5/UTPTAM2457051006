package com.example.utptam2457051006.model

import androidx.annotation.DrawableRes

data class music(
    val nama: String,
    val deskripsi: String,
    val tahun: Int,
    @DrawableRes val imageRes: Int
)
