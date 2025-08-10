package com.ideasprojects.caesar_londono_20250809.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ideasprojects.caesar_londono_20250809.data.local.dao.PromotionDao
import com.ideasprojects.caesar_londono_20250809.data.local.entity.PromotionEntity

@Database(entities = [PromotionEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun promotionDao(): PromotionDao
}
