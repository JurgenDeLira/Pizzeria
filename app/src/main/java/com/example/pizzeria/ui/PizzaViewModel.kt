package com.example.pizzeria.ui

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.pizzeria.data.repository.PizzaRepositoryImpl
import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.domain.usecase.GetAllPizzasUseCase
import com.example.pizzeria.domain.usecase.GetPizzaOfDayUseCase

class PizzaViewModel : ViewModel() {

    private val repo = PizzaRepositoryImpl()
    private val getPizzaUseCase = GetPizzaOfDayUseCase(PizzaRepositoryImpl())
    private val getAllPizzasUseCase = GetAllPizzasUseCase(PizzaRepositoryImpl())

    // mutableStateOf con delegación 'by'
    var pizzaState by mutableStateOf(getPizzaUseCase.execute())
        private set
    var pizzaList by mutableStateOf(getAllPizzasUseCase.execute())
        private set
    var cartItems by mutableStateOf<List<Pizza>>(emptyList())
        private set

    fun refreshPizza() {
        pizzaState = getPizzaUseCase.execute()
    }

    fun refreshPizzaList(){
        pizzaList = getAllPizzasUseCase.execute()
    }
    fun findPizzaByName(name: String?): Pizza? {
        if (name.isNullOrBlank()) return null
        return pizzaList.firstOrNull { it.type == name }
    }
    // Función para agregar una pizza al carrito
    fun addToCart(pizza: Pizza) {
        cartItems = cartItems + pizza
    }

    // Función para limpiar el carrito
    fun clearCart() {
        cartItems = emptyList()
    }
}
