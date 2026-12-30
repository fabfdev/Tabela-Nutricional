package br.com.fabfdev.tabelanutricional.core.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface UiRoute {
    @Serializable
    data object SignIn: UiRoute
    @Serializable
    data object Home: UiRoute
    @Serializable
    data class HealthyRecipeDetails(val healthyRecipeId: String): UiRoute
    @Serializable
    data object Search: UiRoute
}