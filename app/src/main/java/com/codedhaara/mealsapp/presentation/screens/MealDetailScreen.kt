package com.codedhaara.mealsapp.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.graphicsLayer
import androidx.compose.foundation.style.lerp
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import coil3.compose.AsyncImagePainter.State.Empty.painter
import coil3.compose.rememberAsyncImagePainter
import com.codedhaara.mealsapp.navigation.Screen
import com.codedhaara.mealsapp.presentation.viewmodels.MealsViewModel

@OptIn(ExperimentalFoundationStyleApi::class)
@Composable
fun MealDetailScreen(modifier: Modifier = Modifier, mealId: String, mealsViewModel: MealsViewModel = viewModel()) {
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val painter =
        rememberAsyncImagePainter(model = "https://www.themealdb.com/images/media/meals/nmxec11782498644.jpg")
    LaunchedEffect(Unit) {
        mealsViewModel.fetchMealsById(mealId)

    } //ReadMore & bserve during Suggestinos feature
    val meal = mealsViewModel.uiState.collectAsState().value.meal
    meal.
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            val fraction = scrollBehavior.state.collapsedFraction
            val barHeight = lerp(220.dp, 64.dp, fraction)
            Box(Modifier
                .height(barHeight)
                .fillMaxWidth()) {
                Image(
                    painter,
                    null,
                    Modifier
                        .fillMaxSize()
                        .graphicsLayer { alpha = 1f - fraction },
                    contentScale = ContentScale.FillWidth
                )
                LargeTopAppBar(
                    title = { Text("Trip") },
                    colors = TopAppBarDefaults.topAppBarColors(Color.Transparent),
                    scrollBehavior = scrollBehavior
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = innerPadding
        ) {
            items(50) { index ->
                ListItem(headlineContent = { Text("Item #$index") })
            }
        }
    }
}