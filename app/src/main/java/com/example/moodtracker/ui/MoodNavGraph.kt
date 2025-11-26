package com.example.moodtracker.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.moodtracker.MoodTrackerApplication
import com.example.moodtracker.viewmodel.MoodViewModel
import com.example.moodtracker.viewmodel.ViewModelFactory
import androidx.navigation.NavHostController

@Composable
fun MoodNavGraph(
    navController: NavHostController = rememberNavController(),
    application: MoodTrackerApplication,
    modifier: Modifier = Modifier
) {
    val viewModel: MoodViewModel = viewModel(
        factory = ViewModelFactory(application.container.moodRepository)
    )

    NavHost(
        navController = navController,
        startDestination = "main",
        modifier = modifier
    ) {
        composable(route = "main") {
            MainScreen(
                viewModel = viewModel,
                onNavigateToDetail = { moodId ->
                    navController.navigate("detail/$moodId")
                },
                onNavigateToWeeklyReport = {
                    navController.navigate("weekly")
                }
            )
        }

        composable(
            route = "detail/{moodId}",
            arguments = listOf(navArgument("moodId") { type = NavType.LongType })
        ) { backStackEntry ->
            val moodId = backStackEntry.arguments?.getLong("moodId") ?: -1L
            MoodDetailScreen(
                moodId = moodId,
                viewModel = viewModel,
                navController = navController
            )
        }

        composable(route = "weekly") {
            WeeklyReportScreen(viewModel = viewModel, navController = navController)
        }
    }
}
