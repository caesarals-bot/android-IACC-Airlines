package com.ideasprojects.caesar_londono_20250809.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.ideasprojects.caesar_londono_20250809.R
import com.ideasprojects.caesar_londono_20250809.data.local.AppDatabase
import com.ideasprojects.caesar_londono_20250809.data.local.dao.PromotionDao
import com.ideasprojects.caesar_londono_20250809.data.local.entity.PromotionEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
        promotionDaoProvider: Provider<PromotionDao> // Usamos Provider para evitar dependencias circulares
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "iacc_airlines_db"
        )
        .addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Pre-poblar la base de datos en un hilo secundario
                CoroutineScope(Dispatchers.IO).launch {
                    val promotionDao = promotionDaoProvider.get()
                    val promotions = listOf(
                        PromotionEntity(origin = "Santiago", destination = "Miami", price = "$450 USD", imageUrl = R.drawable.miami),
                        PromotionEntity(origin = "Bogotá", destination = "Madrid", price = "$780 USD", imageUrl = R.drawable.madrid),
                        PromotionEntity(origin = "Medellín", destination = "Capurganá", price = "$120 USD", imageUrl = R.drawable.capurgana2),
                        PromotionEntity(origin = "Santiago", destination = "Lisboa", price = "$850 USD", imageUrl = R.drawable.lisboa),
                        PromotionEntity(origin = "Bogotá", destination = "Panamá", price = "$250 USD", imageUrl = R.drawable.panama2)
                    )
                    promotionDao.insertAll(promotions)
                }
            }
        })
        .build()
    }

    @Provides
    @Singleton
    fun providePromotionDao(appDatabase: AppDatabase): PromotionDao {
        return appDatabase.promotionDao()
    }
}
