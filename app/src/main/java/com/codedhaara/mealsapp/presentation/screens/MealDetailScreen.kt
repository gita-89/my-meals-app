package com.codedhaara.mealsapp.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.graphicsLayer
import androidx.compose.foundation.style.lerp
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.rememberAsyncImagePainter
import com.codedhaara.mealsapp.presentation.viewmodels.MealsViewModel

@OptIn(ExperimentalFoundationStyleApi::class)
@Composable
fun MealDetailScreen(
    modifier: Modifier = Modifier,
    mealId: String,
    mealsViewModel: MealsViewModel = viewModel()
) {

    LaunchedEffect(Unit) {
        mealsViewModel.fetchMealsById(mealId)
    }

    val uiState by mealsViewModel.uiState.collectAsState()
    val meal = uiState.meal
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    meal?.let { currentMeal ->
        Scaffold(
            modifier = Modifier
                .fillMaxSize()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            topBar = {
                MealsTopBar(
                    modifier = modifier,
                    scrollBehavior = scrollBehavior,
                    mealName = currentMeal.strMeal,
                    mealImg = currentMeal.strMealThumb,
                )
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp)
            ) {
                currentMeal.strTags?.let {
                    val tags = mealsViewModel.getMealTags(it)
                    if (tags.isNotEmpty()) {
                        item {
                            LazyRow(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp)
                            ) {
                                items(tags) { tag ->
                                    Text(
                                        text = tag,
                                        color = Color.White,
                                        modifier = Modifier
                                            .padding(end = 8.dp)
                                            .background(color = Color.DarkGray, shape = RoundedCornerShape(16.dp))
                                            .border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(16.dp))
                                            .padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalFoundationStyleApi::class)
@Composable
fun MealsTopBar(modifier: Modifier = Modifier, scrollBehavior: TopAppBarScrollBehavior, mealName: String, mealImg: String) {
    val fraction = scrollBehavior.state.collapsedFraction
    val painter = rememberAsyncImagePainter(model = mealImg)

    val barHeight = lerp(220.dp, 64.dp, fraction)
    Box(
        Modifier
            .height(barHeight)
            .fillMaxWidth()
    ) {
        Image(
            painter,
            null,
            Modifier
                .fillMaxSize()
                .graphicsLayer { alpha = 1f - fraction },
            contentScale = ContentScale.FillWidth
        )
        LargeTopAppBar(
            title = { Text(mealName) },
            colors = TopAppBarDefaults.topAppBarColors(Color.Transparent),
            scrollBehavior = scrollBehavior
        )
    }
}
