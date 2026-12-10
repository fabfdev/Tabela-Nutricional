package br.com.fabfdev.tabelanutricional.data.model

import androidx.annotation.StringRes
import br.com.fabfdev.tabelanutricional.ui.component.healthyrecipemoredetails.NutrientUnit

data class HealthyRecipeNutrient(
    val value: Float,
    @StringRes val nameRes: Int,
    val unit: NutrientUnit
)