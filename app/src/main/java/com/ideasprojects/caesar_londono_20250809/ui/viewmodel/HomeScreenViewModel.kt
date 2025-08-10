package com.ideasprojects.caesar_londono_20250809.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.ideasprojects.caesar_londono_20250809.R
import com.ideasprojects.caesar_londono_20250809.domain.model.Promotion
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor() : ViewModel() {

    private val _promotions = MutableStateFlow<List<Promotion>>(emptyList())
    val promotions = _promotions.asStateFlow()

    init {
        loadPromotions()
    }

    private fun loadPromotions() {
        // Datos de ejemplo con las nuevas imágenes.
        _promotions.value = listOf(
            Promotion(1, "Santiago", "Miami", "$450 USD", R.drawable.miami),
            Promotion(2, "Bogotá", "Madrid", "$780 USD", R.drawable.madrid),
            Promotion(3, "Medellín", "Capurganá", "$120 USD", R.drawable.capurgana2),
            Promotion(4, "Santiago", "Lisboa", "$850 USD", R.drawable.lisboa),
            Promotion(5, "Bogotá", "Panamá", "$250 USD", R.drawable.panama2)
        )
    }
}
