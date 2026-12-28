package br.com.fabfdev.tabelanutricional.feature.details.details

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipeNutrient
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.model.NutrientUnit
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.ui.button.*
import br.com.fabfdev.tabelanutricional.core.ui.theme.*
import br.com.fabfdev.tabelanutricional.feature.details.component.healthyrecipedetails.HealthyRecipeMainInfo
import br.com.fabfdev.tabelanutricional.feature.details.component.healthyrecipedetails.HealthyRecipeNutrientBar
import br.com.fabfdev.tabelanutricional.feature.details.moredetails.HealthyRecipeMoreDetailsScreen
import kotlinx.coroutines.launch

private const val MAX_NUTRIENT_BAR_VALUE = 35f
private const val HEALTHY_RECIPE_IMAGE_ANIMATION_DURATION_IN_MILLIS = 1000
private const val HEALTHY_RECIPE_IMAGE_SCALE = 1.2f
private const val HEALTHY_RECIPE_IMAGE_ROTATION = 360f

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthyRecipeDetailsScreen(
    modifier: Modifier = Modifier,
    id: String,
    uiState: HealthyRecipeDetailsUiState,
    onEvent: (HealthyRecipeDetailsEvent) -> Unit,
    onNavigateBack: () -> Unit,
) {
    LaunchedEffect(key1 = Unit) {
        onEvent(HealthyRecipeDetailsEvent.FindHealthyRecipeById(id = id))
    }

    uiState.healthyRecipe?.let { healthyRecipe ->
        val sizing = LocalSizing.current
        var isImageVisible by remember { mutableStateOf(false) }
        val scale = remember { Animatable(initialValue = 0f) }
        val rotation = remember { Animatable(initialValue = 0f) }

        var showMoreDetails by remember { mutableStateOf(false) }
        val coroutineScope = rememberCoroutineScope()
        val moreDetailsSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        LaunchedEffect(key1 = Unit) {
            isImageVisible = true
            scale.animateTo(
                targetValue = HEALTHY_RECIPE_IMAGE_SCALE,
                animationSpec = tween(
                    durationMillis = HEALTHY_RECIPE_IMAGE_ANIMATION_DURATION_IN_MILLIS,
                    easing = FastOutSlowInEasing
                )
            )
        }

        LaunchedEffect(key1 = Unit) {
            rotation.animateTo(
                targetValue = HEALTHY_RECIPE_IMAGE_ROTATION,
                animationSpec = tween(
                    durationMillis = HEALTHY_RECIPE_IMAGE_ANIMATION_DURATION_IN_MILLIS,
                    easing = LinearEasing
                )
            )
        }

        Box(
            modifier = modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(WindowInsets.systemBars.asPaddingValues())
                    .padding(horizontal = sizing.lg),
                verticalArrangement = Arrangement.spacedBy(sizing.md)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    BackButton(
                        modifier = Modifier.shadow(
                            elevation = sizing.lg,
                            shape = CircleShape,
                            spotColor = Primary
                        ),
                        onClick = {
                            onEvent(HealthyRecipeDetailsEvent.OnBackPressed)
                            onNavigateBack()
                        }
                    )
                    LoveButton(
                        modifier = Modifier.shadow(
                            elevation = sizing.lg,
                            shape = CircleShape,
                            spotColor = Primary
                        ),
                        isSelected = uiState.isFavorite,
                        onClick = { isSelected ->
                            onEvent(
                                HealthyRecipeDetailsEvent.UpdateIsFavorite(
                                    id = id,
                                    isFavorite = isSelected
                                )
                            )
                        }
                    )
                }

                if (isImageVisible) {
                    Image(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer {
                                scaleX = scale.value
                                scaleY = scale.value
                                rotationZ = rotation.value
                            }
                            .align(Alignment.CenterHorizontally),
                        painter = painterResource(id = R.drawable.img_dish_with_shadow),
                        contentScale = ContentScale.FillWidth,
                        contentDescription = stringResource(id = R.string.imagem_item_tabela_nutricional)
                    )
                }

                HealthyRecipeMainInfo(
                    recipeName = healthyRecipe.name,
                    calories = healthyRecipe.calories.value,
                    totalPortionInGrams = healthyRecipe.totalPortionInGrams
                )

                HealthyRecipeNutrientBarList(
                    modifier = Modifier.padding(horizontal = sizing.md),
                    healthyRecipe = healthyRecipe,
                )

                Spacer(modifier = Modifier.height(sizing.sm))

                PrimaryButton(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(sizing.x3l)
                        .padding(horizontal = sizing.md),
                    text = stringResource(id = R.string.mais_detalhes),
                    onClick = {
                        showMoreDetails = true
                    }
                )
            }

            Box(
                modifier = Modifier
                    .zIndex(-1f)
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(topStart = sizing.xl, topEnd = sizing.xl))
                    .background(MaterialTheme.colorScheme.surface)
                    .fillMaxWidth()
                    .fillMaxHeight(0.8f)
            )

            if (showMoreDetails) {
                LaunchedEffect(key1 = moreDetailsSheetState) {
                    moreDetailsSheetState.show()
                }

                HealthyRecipeMoreDetailsScreen(
                    sheetState = moreDetailsSheetState,
                    healthyRecipe = healthyRecipe,
                    onDismiss = {
                        coroutineScope.launch {
                            moreDetailsSheetState.hide()
                        }.invokeOnCompletion {
                            if (!moreDetailsSheetState.isVisible) {
                                showMoreDetails = false
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun HealthyRecipeNutrientBarList(modifier: Modifier = Modifier, healthyRecipe: HealthyRecipe) {
    val sizing = LocalSizing.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(sizing.md)
    ) {
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.proteinas),
            value = healthyRecipe.proteins.value,
            maxValue = MAX_NUTRIENT_BAR_VALUE
        )
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.carboidratos),
            value = healthyRecipe.carbohydrates.value,
            maxValue = MAX_NUTRIENT_BAR_VALUE
        )
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.acucar),
            value = healthyRecipe.sugar.value,
            maxValue = MAX_NUTRIENT_BAR_VALUE
        )
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.gorduras),
            value = healthyRecipe.fat.value,
            maxValue = MAX_NUTRIENT_BAR_VALUE
        )
    }
}

@Preview
@Composable
private fun HealthyRecipeDetailsScreenPreview() {
    TabelaNutricionalTheme {
        HealthyRecipeDetailsScreen(
            id = "",
            uiState = HealthyRecipeDetailsUiState(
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
                )
            ),
            onEvent = {},
            onNavigateBack = {},
        )
    }
}