package br.com.fabfdev.tabelanutricional

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.fabfdev.tabelanutricional.core.data.datasource.mock.mockHealthyRecipes
import br.com.fabfdev.tabelanutricional.core.navigation.UiArgument
import br.com.fabfdev.tabelanutricional.core.navigation.UiRoute
import br.com.fabfdev.tabelanutricional.feature.details.details.HealthyRecipeDetailsScreen
import br.com.fabfdev.tabelanutricional.feature.details.details.HealthyRecipeDetailsViewModel
import br.com.fabfdev.tabelanutricional.feature.home.HomeEffect
import br.com.fabfdev.tabelanutricional.feature.home.HomeScreen
import br.com.fabfdev.tabelanutricional.feature.home.HomeViewModel
import br.com.fabfdev.tabelanutricional.feature.search.SearchScreen
import br.com.fabfdev.tabelanutricional.feature.search.SearchViewModel
import br.com.fabfdev.tabelanutricional.feature.signin.SignInEffect
import br.com.fabfdev.tabelanutricional.feature.signin.SignInScreen
import br.com.fabfdev.tabelanutricional.feature.signin.SignInViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun MainNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    val signInViewModel = koinViewModel<SignInViewModel>()
    val signInUiState by signInViewModel.uiState.collectAsStateWithLifecycle()

    val homeViewModel = koinViewModel<HomeViewModel>()
    val homeUiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    val healthyRecipeDetailsViewModel = koinViewModel<HealthyRecipeDetailsViewModel>()
    val healthyRecipeDetailsUiState by healthyRecipeDetailsViewModel.uiState.collectAsStateWithLifecycle()

    val searchViewModel = koinViewModel<SearchViewModel>()
    val searchUiState by searchViewModel.uiState.collectAsStateWithLifecycle()

    val isSignedIn by signInViewModel.isSignedIn.collectAsStateWithLifecycle()
    val signedIn = isSignedIn ?: return

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = if (signedIn) UiRoute.Home else UiRoute.SignIn,
    ) {
        composable<UiRoute.SignIn> {
            val lifecycleOwner = LocalLifecycleOwner.current

            LaunchedEffect(key1 = signInViewModel, key2 = lifecycleOwner) {
                lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    signInViewModel.effect.collect { effect ->
                        when (effect) {
                            SignInEffect.NavigateToHome -> {
                                navController.navigate(UiRoute.Home) {
                                    popUpTo<UiRoute.SignIn> { inclusive = true }
                                }
                            }
                        }
                    }
                }
            }

            SignInScreen(
                uiState = signInUiState,
                onEvent = signInViewModel::onEvent,
                onNavigateToHome = {
                    navController.navigate(UiRoute.Home)
                }
            )
        }

        composable<UiRoute.Home> {
            val lifecycleOwner = LocalLifecycleOwner.current

            LaunchedEffect(key1 = homeViewModel, key2 = lifecycleOwner) {
                lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    homeViewModel.effect.collect { effect ->
                        when (effect) {
                            HomeEffect.NavigateToSignIn -> {
                                navController.navigate(UiRoute.SignIn) {
                                    popUpTo<UiRoute.Home> { inclusive = true }
                                }
                            }
                        }
                    }
                }
            }

            HomeScreen(
                uiState = homeUiState,
                onEvent = homeViewModel::onEvent,
                onNavigateToDetails = { id ->
                    navController.navigate(UiRoute.HealthyRecipeDetails(healthyRecipeId = id))
                },
                onNavigateToSearch = {
                    navController.navigate(UiRoute.Search)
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

        composable<UiRoute.Search> {
            SearchScreen(
                uiState = searchUiState,
                onEvent = searchViewModel::onEvent,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}