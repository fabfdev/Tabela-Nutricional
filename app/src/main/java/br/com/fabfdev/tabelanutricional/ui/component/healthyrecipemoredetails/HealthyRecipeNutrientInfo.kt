package br.com.fabfdev.tabelanutricional.ui.component.healthyrecipemoredetails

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
import br.com.fabfdev.tabelanutricional.R
import br.com.fabfdev.tabelanutricional.ui.theme.LocalSizing
import br.com.fabfdev.tabelanutricional.ui.theme.TabelaNutricionalTheme
import br.com.fabfdev.tabelanutricional.ui.theme.Typography

enum class NutrientUnit(val symbol: String) {
    GRAM("g"),
    MILLIGRAM("mg"),
    KCAL("kcal")
}

@Composable
fun HealthyRecipeNutrientInfo(
    modifier: Modifier = Modifier,
    name: String,
    value: Float,
    unit: NutrientUnit,
    isSubNutrient: Boolean = false,
) {
    val sizing = LocalSizing.current

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = name,
            style = if (isSubNutrient) Typography.bodyMedium else Typography.headlineSmall,
            modifier = Modifier.weight(1f).padding(start = if (isSubNutrient) sizing.md else sizing.x0),
        )
        Text(
            text = stringResource(R.string.valor_nutriente, value, unit.symbol),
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
                name = "Energia",
                value = 221.5f,
                unit = NutrientUnit.KCAL,
            )
            HealthyRecipeNutrientInfo(
                name = "Fibra alimentar",
                value = 5.43f,
                unit = NutrientUnit.GRAM,
                isSubNutrient = true
            )
        }
    }
}