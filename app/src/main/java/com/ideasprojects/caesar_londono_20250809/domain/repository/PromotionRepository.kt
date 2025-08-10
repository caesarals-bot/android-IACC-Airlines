package com.ideasprojects.caesar_londono_20250809.domain.repository

import com.ideasprojects.caesar_londono_20250809.domain.model.Promotion
import kotlinx.coroutines.flow.Flow

interface PromotionRepository {
    fun getPromotions(): Flow<List<Promotion>>
}
