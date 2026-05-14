package com.jatrenamma.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.jatrenamma.app.presentation.screens.home.HomeScreen
import com.jatrenamma.app.presentation.screens.schedule.ScheduleScreen
import com.jatrenamma.app.presentation.screens.lostfound.LostFoundScreen
import com.jatrenamma.app.presentation.screens.lostfound.ReportLostItemScreen
import com.jatrenamma.app.presentation.screens.map.MapScreen
import com.jatrenamma.app.presentation.screens.safety.SafetyScreen
import com.jatrenamma.app.presentation.screens.stories.StoriesScreen
import com.jatrenamma.app.presentation.screens.stories.StoryDetailScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Schedule : Screen("schedule")
    object LostFound : Screen("lost_found")
    object ReportLostItem : Screen("report_lost_item")
    object Map : Screen("map")
    object Safety : Screen("safety")
    object Stories : Screen("stories")
    object StoryDetail : Screen("story_detail/{storyId}") {
        fun createRoute(storyId: String) = "story_detail/$storyId"
    }
}

@Composable
fun JatreNammaNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.Schedule.route) {
            ScheduleScreen(navController = navController)
        }
        composable(Screen.LostFound.route) {
            LostFoundScreen(navController = navController)
        }
        composable(Screen.ReportLostItem.route) {
            ReportLostItemScreen(navController = navController)
        }
        composable(Screen.Map.route) {
            MapScreen(navController = navController)
        }
        composable(Screen.Safety.route) {
            SafetyScreen(navController = navController)
        }
        composable(Screen.Stories.route) {
            StoriesScreen(navController = navController)
        }
        composable(
            route = Screen.StoryDetail.route,
            arguments = listOf(navArgument("storyId") { type = NavType.StringType })
        ) { backStackEntry ->
            StoryDetailScreen(
                storyId = backStackEntry.arguments?.getString("storyId") ?: "",
                navController = navController
            )
        }
    }
}
