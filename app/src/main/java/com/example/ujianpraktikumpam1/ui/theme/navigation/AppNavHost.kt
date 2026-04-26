package com.example.ujianpraktikumpam1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.ujianpraktikumpam1.ui.screens.DashboardScreen
import com.example.ujianpraktikumpam1.ui.screens.DetailScreen
import com.example.ujianpraktikumpam1.ui.screens.HomeScreen
import com.example.ujianpraktikumpam1.viewmodel.TodoViewModel

@Composable
fun AppNavHost(navController: NavHostController) {
    val viewModel: TodoViewModel = viewModel()

    NavHost(navController = navController, startDestination = Dashboard) {


        composable<Dashboard> {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToHome = {
                    navController.navigate(Home)
                }
            )
        }

        composable<Home> {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToDetail = { task ->
                    navController.navigate(Detail(taskId = task.id))
                },
                onNavigateToDashboard = {
                    navController.popBackStack()
                }
            )
        }

        composable<Detail> { backStackEntry ->
            val args = backStackEntry.toRoute<Detail>()

            val task = viewModel.todoList.find { it.id == args.taskId }

            if (task != null) {
                DetailScreen(
                    item = task,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}