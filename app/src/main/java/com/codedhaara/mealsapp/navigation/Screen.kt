package com.codedhaara.mealsapp.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object Home : NavKey

@Serializable
data class MealDetail(val mealId: String) : NavKey
