package com.example.pizzeria.domain.usecase

import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.domain.repository.PizzaRepository

class GetPizzaOfDayUseCase(private val repository: PizzaRepository) {
    fun execute(): Pizza {
        val pizza = repository.getPizzaOfTheDay()
        val discounted = pizza.price * 0.9
        return pizza.copy(price = discounted)
    }
}