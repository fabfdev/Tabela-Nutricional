package br.com.fabfdev.tabelanutricional.ui.screen.navhost

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.mockHealthyRecipes
import br.com.fabfdev.tabelanutricional.core.navigation.UiArgument
import br.com.fabfdev.tabelanutricional.core.navigation.UiRoute
import br.com.fabfdev.tabelanutricional.ui.screen.details.HealthyRecipeDetailsScreen
import br.com.fabfdev.tabelanutricional.ui.screen.details.HealthyRecipeDetailsViewModel
import br.com.fabfdev.tabelanutricional.ui.screen.home.HomeScreen
import br.com.fabfdev.tabelanutricional.ui.screen.home.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val homeViewModel = koinViewModel<HomeViewModel>()
    val homeUiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    val healthyRecipeDetailsViewModel = koinViewModel<HealthyRecipeDetailsViewModel>()
    val healthyRecipeDetailsUiState by healthyRecipeDetailsViewModel.uiState.collectAsStateWithLifecycle()

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = UiRoute.Home,
    ) {
        composable<UiRoute.Home> {
            HomeScreen(
                uiState = homeUiState,
                onEvent = homeViewModel::onEvent,
                onNavigateToDetails = { id ->
                    navController.navigate(UiRoute.HealthyRecipeDetails(healthyRecipeId = id))
                }
            )
        }

        composable<UiRoute.HealthyRecipeDetails> { navBackStackEntry ->
            val healthyRecipeId =
                navBackStackEntry.arguments?.getString(UiArgument.HEALTHY_RECIPE_ID.key)
            healthyRecipeId?.let { id ->
                val healthyRecipe = mockHealthyRecipes.find { it.id.toString() == id }

                if (healthyRecipe == null) return@composable

                HealthyRecipeDetailsScreen(
                    id = healthyRecipeId,
                    uiState = healthyRecipeDetailsUiState,
                    onEvent = healthyRecipeDetailsViewModel::onEvent,
                    onNavigateBack = { navController.popBackStack() },
                )
            }
        }
    }
}