package com.codedhaara.mealsapp.navigation

import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.LocalNavAnimatedContentScope
import androidx.navigation3.ui.NavDisplay
import com.codedhaara.mealsapp.presentation.screens.HomeScreen
import com.codedhaara.mealsapp.presentation.screens.MealDetailScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
) {
    SharedTransitionLayout {
        val backStack = rememberNavBackStack(Home)

        NavDisplay(
            backStack = backStack,
            modifier = modifier,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<Home> {
                    HomeScreen(
                        modifier = modifier,
                        onMealClick = { mealId ->
                            backStack.add(MealDetail(mealId))
                        },
                        sharedTransitionScope = this@SharedTransitionLayout,
                        animatedVisibilityScope = LocalNavAnimatedContentScope.current,
                    )
                }
                entry<MealDetail> { key ->
                    MealDetailScreen(
                        mealId = key.mealId, sharedTransitionScope = this@SharedTransitionLayout,
                        animatedVisibilityScope = LocalNavAnimatedContentScope.current,
                    )
                }
            }
        )
    }
}
