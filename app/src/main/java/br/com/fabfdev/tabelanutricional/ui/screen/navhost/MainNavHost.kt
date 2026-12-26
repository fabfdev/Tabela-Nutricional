package br.com.fabfdev.tabelanutricional.ui.screen.navhost

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.fabfdev.tabelanutricional.core.navigation.UiRoute
import br.com.fabfdev.tabelanutricional.data.model.mock.mockHealthyRecipes
import br.com.fabfdev.tabelanutricional.ui.screen.details.HealthyRecipeDetailsScreen
import br.com.fabfdev.tabelanutricional.ui.screen.home.HomeScreen

@Composable
fun MainNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = UiRoute.Home,
    ) {
        composable<UiRoute.Home> {
            HomeScreen(
                onNavigateToDetails = { id ->
                    navController.navigate(UiRoute.HealthyRecipeDetails(healthyRecipeId = id))
                }
            )
        }

        composable<UiRoute.HealthyRecipeDetails> { navBackStackEntry ->
            val healthyRecipeId = navBackStackEntry.arguments?.getString("healthyRecipeId")
            healthyRecipeId?.let { id ->
                val healthyRecipe = mockHealthyRecipes.find { it.id.toString() == id }

                if (healthyRecipe == null) return@composable

                HealthyRecipeDetailsScreen(
                    healthyRecipe = healthyRecipe,
                    onNavigateBack = { navController.popBackStack() },
                    onFavoriteClick = {}
                )
            }
        }
    }
}