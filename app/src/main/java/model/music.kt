package model

import androidx.annotation.DrawableRes

data class music(
    val nama: String,
    val deskripsi: String,
    val tahun: Int,
    @DrawableRes val imageRes: Int
)
