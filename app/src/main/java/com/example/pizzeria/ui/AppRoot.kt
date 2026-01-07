package com.example.pizzeria.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.pizzeria.data.local.AppDatabase
import com.example.pizzeria.data.repository.CartRepositoryImpl
import com.example.pizzeria.ui.theme.PizzeriaTheme

@Composable
fun AppRoot() {
    PizzeriaTheme {
        val context = LocalContext.current
        val navController = rememberNavController()

        val pizzaViewModel: PizzaViewModel = viewModel()

        val database = remember { AppDatabase.getInstance(context) }
        val repository = remember { CartRepositoryImpl(database.cartDao()) }

        val cartViewModel: CartViewModel = viewModel(
            factory = object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    @Suppress("UNCHECKED_CAST")
                    return CartViewModel(repository) as T
                }
            }
        )

        NavHost(navController = navController, startDestination = "menu") {
            composable("menu") {
                MenuScreen(
                    navController = navController,
                    pizzaViewModel = pizzaViewModel,
                    cartViewModel = cartViewModel
                )
            }
            composable("detalle/{pizzaName}") { backStackEntry ->
                val pizzaName = backStackEntry.arguments?.getString("pizzaName")
                PizzaDetailScreen(
                    pizzaName = pizzaName,
                    pizzaViewModel = pizzaViewModel,
                    cartViewModel = cartViewModel,
                    navController = navController
                )
            }
            composable("carrito") {
                CartScreen(
                    cartViewModel = cartViewModel,
                    navController = navController
                )
            }
        }
    }
}