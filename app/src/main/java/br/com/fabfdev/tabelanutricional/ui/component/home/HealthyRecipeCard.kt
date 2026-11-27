package br.com.fabfdev.tabelanutricional.ui.component.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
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
import br.com.fabfdev.tabelanutricional.R
import br.com.fabfdev.tabelanutricional.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.ui.theme.Typography

data class HealthyRecipe(
    val title: String,
    val calories: Float,
    val proteins: Float,
    val carbohydrates: Float,
    @DrawableRes val imageRes: Int,
)

@Composable
fun HealthyRecipeCard(modifier: Modifier = Modifier, healthyRecipe: HealthyRecipe) {
    val sizing = LocalSizing.current
    Row(modifier = modifier.fillMaxWidth()) {
        Image(
            modifier = Modifier
                .size(sizing.x2l)
                .clip(shape = RoundedCornerShape(sizing.md)),
            painter = painterResource(id = healthyRecipe.imageRes),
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
                    text = healthyRecipe.title,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    style = Typography.headlineMedium,
                )
                Text(
                    text = stringResource(R.string.kcal_da_receita, healthyRecipe.calories),
                    style = Typography.bodyLarge
                )
            }
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(
                    R.string.g_proteinas_g_carboidratos_da_receita,
                    healthyRecipe.proteins,
                    healthyRecipe.carbohydrates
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
                        title = "Salada variada",
                        imageRes = R.drawable.img_assorted_salad,
                        calories = 228.15f,
                        proteins = 13.13f,
                        carbohydrates = 22.80f,
                    )
                )
            }
        }
    }
}