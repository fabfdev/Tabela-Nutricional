package br.com.fabfdev.tabelanutricional.feature.details.moredetails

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
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipeNutrient
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.model.NutrientUnit
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.core.ui.theme.SurfaceElement
import br.com.fabfdev.tabelanutricional.core.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.core.ui.theme.Typography
import br.com.fabfdev.tabelanutricional.feature.details.component.healthyrecipemoredetails.HealthyRecipeNutrientInfo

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
                healthyRecipe = HealthyRecipe(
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
                ),
                onDismiss = {}
            )
        }
    }
}