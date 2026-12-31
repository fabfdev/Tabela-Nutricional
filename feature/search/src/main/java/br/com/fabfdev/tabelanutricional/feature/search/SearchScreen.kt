package br.com.fabfdev.tabelanutricional.feature.search

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipeNutrient
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.model.NutrientUnit
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.ui.button.BackButton
import br.com.fabfdev.tabelanutricional.core.ui.component.HealthyRecipeCard
import br.com.fabfdev.tabelanutricional.core.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.Sizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.core.ui.theme.Typography
import java.util.UUID

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    uiState: SearchUiState,
    onEvent: (SearchEvent) -> Unit,
    onNavigateBack: () -> Unit,
) {
    val sizing = LocalSizing.current

    var term by rememberSaveable { mutableStateOf(uiState.searchTerm) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(WindowInsets.systemBars.asPaddingValues())
    ) {
        SearchHeader(
            modifier = Modifier
                .padding(horizontal = sizing.sm)
                .padding(bottom = sizing.md),
            onBackPressed = onNavigateBack,
        )
        Box(
            modifier = Modifier
                .zIndex(-1f)
                .background(MaterialTheme.colorScheme.surface)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .padding(sizing.md),
                verticalArrangement = Arrangement.spacedBy(sizing.md)
            ) {
                SearchField(
                    value = term,
                    onValueChange = { value ->
                        term = value
                        onEvent(SearchEvent.SearchChanged(value))
                    },
                    onSearch = {}
                )
                HealthyRecipeList(
                    modifier = Modifier,
                    healthyRecipes = uiState.healthyRecipeList,
                    onNavigateToDetails = {}
                )
            }
            Text(
                text = "Nenhuma busca encontrada",
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@Composable
fun SearchHeader(
    modifier: Modifier = Modifier,
    sizing: Sizing = LocalSizing.current,
    onBackPressed: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
    ) {
        BackButton(
            modifier = Modifier.shadow(
                elevation = sizing.lg,
                shape = CircleShape,
                spotColor = MaterialTheme.colorScheme.primary
            ),
            onClick = onBackPressed,
        )
        Text(
            text = "Buscar receitas",
            modifier = Modifier.align(Alignment.Center),
            style = Typography.headlineMedium
        )
    }
}

@Composable
fun SearchField(
    modifier: Modifier = Modifier,
    value: String,
    sizing: Sizing = LocalSizing.current,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    OutlinedTextField(
        modifier = modifier
            .fillMaxWidth(),
        value = value,
        onValueChange = onValueChange,
        leadingIcon = {
            Icon(
                painterResource(id = R.drawable.ic_search),
                contentDescription = "",
                tint = MaterialTheme.colorScheme.primary
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Search
        ),
        placeholder = { Text(text = "Buscar") },
        keyboardActions = KeyboardActions(onSearch = { onSearch() }),
        shape = RoundedCornerShape(sizing.md),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSecondary,
            focusedPlaceholderColor = MaterialTheme.colorScheme.onSecondary,
            unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
            focusedTextColor = MaterialTheme.colorScheme.onBackground,
            unfocusedBorderColor = MaterialTheme.colorScheme.primary,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
        )
    )
}

@Composable
fun HealthyRecipeList(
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

@Preview(showBackground = true)
@Composable
private fun SearchHeaderPreview() {
    TabelaNutricionalTheme {
        SearchHeader(onBackPressed = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchFieldPreview() {
    TabelaNutricionalTheme {
        SearchField(
            value = "",
            onValueChange = {},
            onSearch = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HealthyRecipeListPreview() {
    val recipe = HealthyRecipe(
        name = "Salada variada",
        imageKey = "img_assorted_salad",
        calories = HealthyRecipeNutrient(
            value = 221.15f,
            unit = NutrientUnit.KCAL,
            type = NutrientType.CALORIES,
        ),
        proteins = HealthyRecipeNutrient(
            value = 15.13f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.PROTEINS,
        ),
        carbohydrates = HealthyRecipeNutrient(
            value = 18.40f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.CARBOHYDRATES,
        ),
        sugar = HealthyRecipeNutrient(
            value = 4.88f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.SUGAR,
        ),
        fat = HealthyRecipeNutrient(
            value = 5.18f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.FAT,
        ),
        totalFat = HealthyRecipeNutrient(
            value = 5.18f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.TOTAL_FAT,
        ),
        fiber = HealthyRecipeNutrient(
            value = 5.83f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.FIBER,
        ),
        saturatedFat = HealthyRecipeNutrient(
            value = 0.86f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.SATURATED_FAT,
        ),
        transFat = HealthyRecipeNutrient(
            value = 0.00f,
            unit = NutrientUnit.GRAM,
            type = NutrientType.TRANS_FAT,
        ),
        cholesterol = HealthyRecipeNutrient(
            value = 0.00f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.CHOLESTEROL,
        ),
        sodium = HealthyRecipeNutrient(
            value = 243.03f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.SODIUM,
        ),
        potassium = HealthyRecipeNutrient(
            value = 291.85f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.POTASSIUM,
        ),
        calcium = HealthyRecipeNutrient(
            value = 49.02f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.CALCIUM,
        ),
        iron = HealthyRecipeNutrient(
            value = 2.91f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.IRON,
        ),
        magnesium = HealthyRecipeNutrient(
            value = 48.23f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.MAGNESIUM,
        ),
        vitaminC = HealthyRecipeNutrient(
            value = 29.49f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.VITAMIN_C,
        ),
        vitaminD = HealthyRecipeNutrient(
            value = 24.88f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.VITAMIN_D,
        ),
        vitaminB6 = HealthyRecipeNutrient(
            value = 32.40f,
            unit = NutrientUnit.MILLIGRAM,
            type = NutrientType.VITAMIN_B6,
        ),
        totalPortionInGrams = 240,
    )
    val data =
        listOf(recipe, recipe.copy(id = UUID.randomUUID()), recipe.copy(id = UUID.randomUUID()))
    TabelaNutricionalTheme {
        HealthyRecipeList(
            healthyRecipes = data,
            onNavigateToDetails = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SearchScreenPreview() {
    TabelaNutricionalTheme {
        SearchScreen(
            uiState = SearchUiState(),
            onEvent = {},
            onNavigateBack = {}
        )
    }
}