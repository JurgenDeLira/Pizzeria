package com.example.pizzeria.domain.usecase
import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.domain.repository.PizzaRepository


class GetPizzaUseCase(private val repository: PizzaRepository) {
    fun execute(): Pizza {
        val pizza = repository.getPizzaOfTheDay()
        // Lógica del negocio: aplica una promoción del día
        val discountedPrice = pizza.price * 0.9
        return pizza.copy(price = discountedPrice)
    }
}