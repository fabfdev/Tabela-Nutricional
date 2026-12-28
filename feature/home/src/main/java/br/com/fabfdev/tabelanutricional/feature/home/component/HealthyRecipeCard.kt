package br.com.fabfdev.tabelanutricional.feature.home.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipeNutrient
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.model.NutrientUnit
import br.com.fabfdev.tabelanutricional.core.ui.theme.*
import br.com.fabfdev.tabelanutricional.core.ui.util.toContentDrawableRes

@Composable
fun HealthyRecipeCard(
    modifier: Modifier = Modifier,
    healthyRecipe: HealthyRecipe,
    onClick: (String) -> Unit
) {
    val sizing = LocalSizing.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onClick(healthyRecipe.id.toString())
            }
    ) {
        Image(
            modifier = Modifier
                .size(sizing.x3l)
                .clip(shape = RoundedCornerShape(sizing.md)),
            painter = painterResource(id = healthyRecipe.imageKey.toContentDrawableRes()),
            contentDescription = stringResource(R.string.imagem_item_tabela_nutricional)
        )
        Spacer(modifier = Modifier.width(sizing.md))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(sizing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    modifier = Modifier.weight(1f),
                    text = healthyRecipe.name,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    style = Typography.headlineMedium,
                )
                Text(
                    text = stringResource(R.string.valor_kcal, healthyRecipe.calories.value),
                    style = Typography.bodyLarge
                )
            }
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(
                    R.string.g_proteinas_g_carboidratos_da_receita,
                    healthyRecipe.proteins.value,
                    healthyRecipe.carbohydrates.value
                ),
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
                style = Typography.bodyLarge.copy(color = MaterialTheme.colorScheme.onSecondary),
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2)
@Composable
private fun HealthyRecipeCardPreview() {
    val sizing = LocalSizing.current
    TabelaNutricionalTheme {
        Column(
            modifier = Modifier.padding(sizing.md),
            verticalArrangement = Arrangement.spacedBy(sizing.md)
        ) {
            repeat(5) {
                HealthyRecipeCard(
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
                    onClick = {}
                )
            }
        }
    }
}