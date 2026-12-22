package br.com.fabfdev.tabelanutricional.ui.screen.moredetails

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fabfdev.tabelanutricional.R
import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.data.model.mock.mockHealthyRecipes
import br.com.fabfdev.tabelanutricional.ui.component.healthyrecipemoredetails.HealthyRecipeNutrientInfo
import br.com.fabfdev.tabelanutricional.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.ui.theme.SurfaceElement
import br.com.fabfdev.tabelanutricional.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.ui.theme.Typography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthyRecipeMoreDetailsScreen(
    modifier: Modifier = Modifier,
    sheetState: SheetState,
    healthyRecipe: HealthyRecipe,
    onDismiss: () -> Unit,
) {
    val isPreview = LocalInspectionMode.current

    LaunchedEffect(key1 = Unit) {
        if (isPreview) {
            sheetState.expand()
        }
    }

    val sizing = LocalSizing.current

    ModalBottomSheet(
        modifier = modifier,
        contentColor = MaterialTheme.colorScheme.onBackground,
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        dragHandle = {
            Box(
                modifier = Modifier.padding(sizing.md),
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth(0.2f)
                        .height(sizing.sm)
                ) {
                    drawRoundRect(
                        color = SurfaceElement,
                        cornerRadius = CornerRadius(x = 8.dp.toPx(), y = 8.dp.toPx())
                    )
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = sizing.md)
                .padding(bottom = sizing.lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(sizing.md)
        ) {
            Text(
                text = stringResource(id = R.string.mais_detalhes),
                style = Typography.headlineMedium,
            )

            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.calories)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.proteins)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.carbohydrates)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.fiber, isSubNutrient = true)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.sugar, isSubNutrient = true)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.totalFat)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.saturatedFat, isSubNutrient = true)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.transFat, isSubNutrient = true)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.cholesterol)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.sodium)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.potassium)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.calcium)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.iron)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.magnesium)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.vitaminC)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.vitaminD)
            HealthyRecipeNutrientInfo(nutrient = healthyRecipe.vitaminB6)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun HealthyRecipeMoreDetailsScreenPreview() {
    TabelaNutricionalTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceElement)
        ) {
            HealthyRecipeMoreDetailsScreen(
                sheetState = rememberModalBottomSheetState(),
                healthyRecipe = mockHealthyRecipes.first(),
                onDismiss = {}
            )
        }
    }
}