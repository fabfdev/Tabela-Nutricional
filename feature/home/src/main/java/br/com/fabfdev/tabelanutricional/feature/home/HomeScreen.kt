package br.com.fabfdev.tabelanutricional.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.WellnessNews
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.core.ui.theme.Typography
import br.com.fabfdev.tabelanutricional.core.ui.component.HealthyRecipeCard
import br.com.fabfdev.tabelanutricional.feature.home.component.WelcomeHeader
import br.com.fabfdev.tabelanutricional.feature.home.component.WellnessNewsCard

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
    onNavigateToDetails: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
) {
    val sizing = LocalSizing.current

    LaunchedEffect(key1 = Unit) {
        onEvent(HomeEvent.OnInit)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else {
            if (uiState.homeContent != null) {
                Column(
                    modifier = Modifier.padding(sizing.md)
                ) {
                    WelcomeHeader(
                        username = uiState.userName.orEmpty(),
                        onNotificationBellClick = {},
                        onSearchClick = {
                            onNavigateToSearch()
                        },
                        onSignOut = {
                            onEvent(HomeEvent.SignOut)
                        },
                    )
                    Spacer(modifier = Modifier.height(sizing.x2l))
                    Text(
                        text = stringResource(id = R.string.titulo_saude_em_foco),
                        style = Typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(sizing.lg))
                    WellnessNewsList(
                        newsList = uiState.homeContent.wellnessNewsList,
                        cardWidth = sizing.x5l
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF2F2F2))
                        .padding(sizing.md)
                ) {
                    Text(
                        text = stringResource(id = R.string.titulo_tabela_nutricional),
                        style = Typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(sizing.lg))
                    HealthyRecipeList(
                        healthyRecipes = uiState.homeContent.healthyRecipeList,
                        onNavigateToDetails = onNavigateToDetails,
                    )
                }
            }
        }
    }
}

@Composable
private fun WellnessNewsList(
    modifier: Modifier = Modifier,
    newsList: List<WellnessNews>,
    cardWidth: Dp
) {
    val sizing = LocalSizing.current
    LazyRow(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(sizing.md)) {
        items(items = newsList, key = { it.id }) {
            WellnessNewsCard(
                modifier = Modifier.width(cardWidth),
                wellnessNews = it
            )
        }
    }
}

@Composable
private fun HealthyRecipeList(
    modifier: Modifier = Modifier,
    healthyRecipes: List<HealthyRecipe>,
    onNavigateToDetails: (String) -> Unit,
) {
    val sizing = LocalSizing.current
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(sizing.md)) {
        items(items = healthyRecipes, key = { it.id }) {
            HealthyRecipeCard(
                healthyRecipe = it,
                onClick = { id ->
                    onNavigateToDetails(id)
                }
            )
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    TabelaNutricionalTheme {
        HomeScreen(
            uiState = HomeUiState(),
            onEvent = {},
            onNavigateToDetails = {},
            onNavigateToSearch = {},
        )
    }
}