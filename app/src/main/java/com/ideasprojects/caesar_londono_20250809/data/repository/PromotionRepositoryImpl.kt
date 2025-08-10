package com.ideasprojects.caesar_londono_20250809.data.repository

import com.ideasprojects.caesar_londono_20250809.data.local.dao.PromotionDao
import com.ideasprojects.caesar_londono_20250809.data.local.entity.PromotionEntity
import com.ideasprojects.caesar_londono_20250809.domain.model.Promotion
import com.ideasprojects.caesar_londono_20250809.domain.repository.PromotionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PromotionRepositoryImpl @Inject constructor(
    private val dao: PromotionDao
) : PromotionRepository {

    override fun getPromotions(): Flow<List<Promotion>> {
        return dao.getAllPromotions().map {
            entities -> entities.map { it.toDomain() }
        }
    }
}

// Función de extensión para mapear de la Entidad (capa de datos) al Modelo (capa de dominio)
fun PromotionEntity.toDomain(): Promotion {
    return Promotion(
        id = this.id,
        origin = this.origin,
        destination = this.destination,
        price = this.price,
        imageUrl = this.imageUrl
    )
}
