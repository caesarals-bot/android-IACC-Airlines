package com.ideasprojects.caesar_londono_20250809.domain.model

import androidx.annotation.DrawableRes

data class Promotion(
    val id: Int,
    val origin: String,
    val destination: String,
    val price: String,
    @DrawableRes val imageUrl: Int // Usaremos un recurso drawable por ahora
)
