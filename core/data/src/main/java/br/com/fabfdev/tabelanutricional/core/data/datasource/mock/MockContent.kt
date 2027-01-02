package br.com.fabfdev.tabelanutricional.core.data.datasource.mock

import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipe
import br.com.fabfdev.tabelanutricional.core.model.HealthyRecipeNutrient
import br.com.fabfdev.tabelanutricional.core.model.NutrientType
import br.com.fabfdev.tabelanutricional.core.model.NutrientUnit
import br.com.fabfdev.tabelanutricional.core.model.WellnessNews
import br.com.fabfdev.tabelanutricional.core.model.WellnessNewsTag
import java.util.UUID

val mockWellnessNews = listOf(
    WellnessNews(
        imageKey = "img_nutritional_news_1",
        tags = listOf(
            WellnessNewsTag.WELLNESS,
            WellnessNewsTag.NUTRITION,
        ),
        title = "A importância da tabela nutricional na alimentação consciente",
        readTimeInMinutes = 5,
    ),
    WellnessNews(
        imageKey = "img_nutritional_news_2",
        tags = listOf(
            WellnessNewsTag.FOOD_EDUCATION,
        ),
        title = "Tabelas nutricionais: desvendando os segredos por trás dos rótulos",
        readTimeInMinutes = 4,
    ),
    WellnessNews(
        imageKey = "img_nutritional_news_3",
        tags = listOf(
            WellnessNewsTag.FOOD_EDUCATION,
        ),
        title = "Como ler corretamente uma tabela nutricional",
        readTimeInMinutes = 6,
    ),
)

private val referenceRecipe = HealthyRecipe(
    id = UUID.fromString("682ab3c2-2c69-4a34-be42-cbf2d356720c"),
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

val mockHealthyRecipes = listOf(
    referenceRecipe,
    referenceRecipe.copy(
        id = UUID.fromString("9350f2f7-ebc6-442f-bfcb-ce7c8dc426c7"),
        name = "Omelete de queijo e espinafre",
        imageKey = "img_cheese_and_spinach_omelette",
        calories = referenceRecipe.calories.copy(value = 280.10f),
        proteins = referenceRecipe.proteins.copy(value = 20.50f),
        carbohydrates = referenceRecipe.carbohydrates.copy(value = 10.30f),
    ),
    referenceRecipe.copy(
        id = UUID.fromString("a7934677-2e7e-454f-ae8b-6e58194e8f19"),
        name = "Panqueca de aveia e banana",
        imageKey = "img_oatmeal_and_banana_pancakes",
        calories = referenceRecipe.calories.copy(value = 250.60f),
        proteins = referenceRecipe.proteins.copy(value = 8.75f),
        carbohydrates = referenceRecipe.carbohydrates.copy(value = 4.20f),
    ),
    referenceRecipe.copy(
        id = UUID.fromString("a6883f80-a3f8-40ac-b195-86959abed64a"),
        name = "Tofu grelhado",
        imageKey = "img_grilled_tofu",
        calories = referenceRecipe.calories.copy(value = 221.15f),
        proteins = referenceRecipe.proteins.copy(value = 15.13f),
        carbohydrates = referenceRecipe.carbohydrates.copy(value = 18.40f),
    ),
    referenceRecipe.copy(
        id = UUID.fromString("d2037156-3acd-4c74-89e3-420a166c78cc"),
        name = "Iogurte natural com granola",
        imageKey = "img_natural_yogurt_with_granola",
        calories = referenceRecipe.calories.copy(value = 190.30f),
        proteins = referenceRecipe.proteins.copy(value = 12.10f),
        carbohydrates = referenceRecipe.carbohydrates.copy(value = 30.15f),
    ),
)
