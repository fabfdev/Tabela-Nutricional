package br.com.fabfdev.tabelanutricional.core.model

enum class NutrientType {
    CALORIES,
    PROTEINS,
    CARBOHYDRATES,
    FIBER,
    SUGAR,
    FAT,
    TOTAL_FAT,
    SATURATED_FAT,
    TRANS_FAT,
    CHOLESTEROL,
    SODIUM,
    POTASSIUM,
    CALCIUM,
    IRON,
    MAGNESIUM,
    VITAMIN_C,
    VITAMIN_D,
    VITAMIN_B6,
}

data class HealthyRecipeNutrient(
    val value: Float,
    val type: NutrientType,
    val unit: NutrientUnit
)