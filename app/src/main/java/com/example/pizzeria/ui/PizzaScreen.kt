package com.example.pizzeria.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PizzaScreen(
    viewModel: PizzaViewModel = viewModel()
) {
    val pizza = viewModel.getPizzaOfTheDay()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Pizza del día: ${pizza.type} (${pizza.size}) - $${pizza.price}")
    }
}