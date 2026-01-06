package com.example.pizzeria.domain.usecase

import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.domain.repository.PizzaRepository

class GetAllPizzasUseCase(private val repository: PizzaRepository) {
    fun execute(): List<Pizza> = repository.getAllPizzas()
}
