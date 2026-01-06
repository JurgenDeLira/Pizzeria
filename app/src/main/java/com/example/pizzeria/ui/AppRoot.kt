package com.example.pizzeria.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pizzeria.ui.theme.PizzeriaTheme

@Composable
fun AppRoot() {
    PizzeriaTheme {
        val navController = rememberNavController()
        val pizzaViewModel: PizzaViewModel = viewModel()

        NavHost(
            navController = navController,
            startDestination = "menu"
        ) {
            composable("menu") {
                MenuScreen(navController = navController, viewModel = pizzaViewModel)
            }

            composable("detalle/{pizzaName}") { backStackEntry ->
                val pizzaName = backStackEntry.arguments?.getString("pizzaName")
                PizzaDetailScreen(pizzaName = pizzaName, viewModel = pizzaViewModel)
            }
        }
    }
}