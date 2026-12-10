package br.com.fabfdev.tabelanutricional.ui.screen.details

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.zIndex
import br.com.fabfdev.tabelanutricional.R
import br.com.fabfdev.tabelanutricional.data.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.data.model.mock.mockHealthyRecipes
import br.com.fabfdev.tabelanutricional.ui.component.BackButton
import br.com.fabfdev.tabelanutricional.ui.component.LoveButton
import br.com.fabfdev.tabelanutricional.ui.component.PrimaryButton
import br.com.fabfdev.tabelanutricional.ui.component.healthyrecipedetails.HealthyRecipeMainInfo
import br.com.fabfdev.tabelanutricional.ui.component.healthyrecipedetails.HealthyRecipeNutrientBar
import br.com.fabfdev.tabelanutricional.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.ui.theme.Primary
import br.com.fabfdev.tabelanutricional.ui.theme.TabelaNutricionalTheme

@Composable
fun HealthyRecipeDetailsScreen(
    modifier: Modifier = Modifier,
    healthyRecipe: HealthyRecipe
) {
    val sizing = LocalSizing.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(sizing.lg),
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
                    onClick = {}
                )
                LoveButton(
                    modifier = Modifier.shadow(
                        elevation = sizing.lg,
                        shape = CircleShape,
                        spotColor = Primary
                    ),
                    onClick = {}
                )
            }

            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally)
                    .scale(1.2f),
                painter = painterResource(id = R.drawable.img_dish_with_shadow),
                contentScale = ContentScale.FillWidth,
                contentDescription = stringResource(id = R.string.imagem_item_tabela_nutricional)
            )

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
                text = stringResource(id = R.string.mais_detalhes)
            ) { }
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
            maxValue = 35f
        )
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.carboidratos),
            value = healthyRecipe.carbohydrates.value,
            maxValue = 35f
        )
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.acucar),
            value = healthyRecipe.sugar.value,
            maxValue = 35f
        )
        HealthyRecipeNutrientBar(
            name = stringResource(R.string.gorduras),
            value = healthyRecipe.fat.value,
            maxValue = 35f
        )
    }
}

@Preview
@Composable
private fun HealthyRecipeDetailsScreenPreview() {
    TabelaNutricionalTheme {
        HealthyRecipeDetailsScreen(
            healthyRecipe = mockHealthyRecipes.first()
        )
    }
}