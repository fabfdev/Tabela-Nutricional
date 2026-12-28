package br.com.fabfdev.tabelanutricional.feature.details.component.healthyrecipemoredetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.fabfdev.tabelanutricional.core.ui.R
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipeNutrient
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.model.NutrientUnit
import br.com.fabfdev.tabelanutricional.core.ui.theme.*
import br.com.fabfdev.tabelanutricional.core.ui.util.labelRes

@Composable
fun HealthyRecipeNutrientInfo(
    modifier: Modifier = Modifier,
    nutrient: HealthyRecipeNutrient,
    isSubNutrient: Boolean = false,
) {
    val sizing = LocalSizing.current

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(id = nutrient.type.labelRes()),
            style = if (isSubNutrient) Typography.bodyMedium else Typography.headlineSmall,
            modifier = Modifier
                .weight(1f)
                .padding(start = if (isSubNutrient) sizing.md else sizing.x0),
        )
        Text(
            text = stringResource(R.string.valor_nutriente, nutrient.value, nutrient.unit.symbol),
            style = Typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HealthyRecipeNutrientInfoPreview() {
    TabelaNutricionalTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            HealthyRecipeNutrientInfo(
                nutrient = HealthyRecipeNutrient(
                    value = 15.13f,
                    unit = NutrientUnit.GRAM,
                    type = NutrientType.PROTEINS,
                )
            )
            HealthyRecipeNutrientInfo(
                nutrient = HealthyRecipeNutrient(
                    value = 32.40f,
                    unit = NutrientUnit.MILLIGRAM,
                    type = NutrientType.VITAMIN_B6,
                )
            )
        }
    }
}