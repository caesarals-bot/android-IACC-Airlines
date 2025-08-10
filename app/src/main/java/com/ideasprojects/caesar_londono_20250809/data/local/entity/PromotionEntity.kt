package com.ideasprojects.caesar_londono_20250809.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "promotions")
data class PromotionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val origin: String,
    val destination: String,
    val price: String,
    val imageUrl: Int // Room puede almacenar el Int del recurso drawable
)
