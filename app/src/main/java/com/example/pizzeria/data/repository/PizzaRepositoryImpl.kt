package com.example.pizzeria.data.repository
import com.example.pizzeria.R
import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.domain.repository.PizzaRepository


class PizzaRepositoryImpl : PizzaRepository {
    private val pizzas = listOf(
        Pizza("Pepperoni", 180.0, R.drawable.pepperoni),
        Pizza("Hawaiana", 160.0, R.drawable.hawaiana),
        Pizza("Mexicana", 190.0, R.drawable.mexicana)
    )

    override fun getPizzaOfTheDay(): Pizza {
        return pizzas.random()
    }

    override fun getAllPizzas(): List<Pizza> = pizzas

}



