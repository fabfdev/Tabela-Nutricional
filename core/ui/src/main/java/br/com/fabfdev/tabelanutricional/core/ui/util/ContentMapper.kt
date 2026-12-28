package br.com.fabfdev.tabelanutricional.core.ui.util

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.ui.R

@StringRes
fun NutrientType.labelRes(): Int = when (this) {
    NutrientType.CALORIES -> R.string.energia
    NutrientType.PROTEINS -> R.string.proteinas
    NutrientType.CARBOHYDRATES -> R.string.carboidratos
    NutrientType.FIBER -> R.string.fibra_alimentar
    NutrientType.SUGAR -> R.string.acucar
    NutrientType.FAT -> R.string.gorduras
    NutrientType.TOTAL_FAT -> R.string.gorduras_totais
    NutrientType.SATURATED_FAT -> R.string.gorduras_saturadas
    NutrientType.TRANS_FAT -> R.string.gorduras_trans
    NutrientType.CHOLESTEROL -> R.string.colesterol
    NutrientType.SODIUM -> R.string.sodio
    NutrientType.POTASSIUM -> R.string.potassio
    NutrientType.CALCIUM -> R.string.calcio
    NutrientType.IRON -> R.string.ferro
    NutrientType.MAGNESIUM -> R.string.magnesio
    NutrientType.VITAMIN_C -> R.string.vitamina_c
    NutrientType.VITAMIN_D -> R.string.vitamina_d
    NutrientType.VITAMIN_B6 -> R.string.vitamina_b6
}

@DrawableRes
fun String.toContentDrawableRes(): Int = when (this) {
    "img_nutritional_news_1" -> R.drawable.img_nutritional_news_1
    "img_nutritional_news_2" -> R.drawable.img_nutritional_news_2
    "img_nutritional_news_3" -> R.drawable.img_nutritional_news_3
    "img_assorted_salad" -> R.drawable.img_assorted_salad
    "img_cheese_and_spinach_omelette" -> R.drawable.img_cheese_and_spinach_omelette
    "img_oatmeal_and_banana_pancakes" -> R.drawable.img_oatmeal_and_banana_pancakes
    "img_grilled_tofu" -> R.drawable.img_grilled_tofu
    "img_natural_yogurt_with_granola" -> R.drawable.img_natural_yogurt_with_granola
    else -> R.drawable.img_assorted_salad
}
