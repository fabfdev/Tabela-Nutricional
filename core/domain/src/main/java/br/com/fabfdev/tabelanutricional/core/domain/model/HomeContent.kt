package br.com.fabfdev.tabelanutricional.core.domain.model

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.WellnessNews

data class HomeContent(
    val wellnessNewsList: List<WellnessNews>,
    val healthyRecipeList: List<HealthyRecipe>,
)