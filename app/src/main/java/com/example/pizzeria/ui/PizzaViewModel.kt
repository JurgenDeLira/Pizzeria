package com.example.pizzeria.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pizzeria.data.repository.PizzaRepositoryImpl
import com.example.pizzeria.domain.usecase.GetAllPizzasUseCase
import com.example.pizzeria.domain.usecase.GetPizzaOfDayUseCase

class PizzaViewModel : ViewModel() {

    private val repo = PizzaRepositoryImpl()
    private val getPizzaUseCase = GetPizzaOfDayUseCase(repo)
    private val getAllPizzasUseCase = GetAllPizzasUseCase(repo)

    var pizzaState by mutableStateOf(getPizzaUseCase.execute())
        private set

    var pizzaList by mutableStateOf(getAllPizzasUseCase.execute())
        private set

    fun refreshPizza() {
        pizzaState = getPizzaUseCase.execute()
    }

    fun refreshPizzaList() {
        pizzaList = getAllPizzasUseCase.execute()
    }
}