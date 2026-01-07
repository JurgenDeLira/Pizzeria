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
        val vm: PizzaViewModel = viewModel() // compartido

        NavHost(navController = navController, startDestination = "menu") {
            composable("menu") { MenuScreen(navController, vm) }
            composable("detalle/{pizzaName}") { backStackEntry ->
                val pizzaName = backStackEntry.arguments?.getString("pizzaName")
                PizzaDetailScreen(
                    pizzaName = pizzaName,
                    viewModel = vm,
                    navController = navController
                )
            }
            composable("carrito") { CartScreen(vm, navController) }
        }
    }
}