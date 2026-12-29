package com.codedhaara.mealsapp.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codedhaara.mealsapp.data.datasource.RetrofitClient
import com.codedhaara.mealsapp.domain.entity.Category
import com.codedhaara.mealsapp.domain.entity.Country
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.domain.repository.MealsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MealsViewModel: ViewModel() {

    data class MealUiState(
        val isLoading: Boolean = false,
        val meal : Meal? = null,
    )

    val mealsRepository = MealsRepository(RetrofitClient)

    private val _mealUiState = MutableStateFlow<MealUiState>(MealUiState())
    val uiState: StateFlow<MealUiState> = _mealUiState.asStateFlow()



     fun fetchMealsById(mealId:String){
         viewModelScope.launch {
           val mealfetched =   mealsRepository.getMealsById(mealId)
             _mealUiState.update { it -> it.copy(meal = mealfetched)

             }
         }
    }

    fun getMealTags(fullString: String?): List<String> {
        if (fullString.isNullOrBlank()) return emptyList()
        return fullString.split(",").map { it.trim() }.filter { it.isNotEmpty() }
    }
}