package com.example.pizzeria.data.repository
import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.domain.repository.PizzaRepository


class PizzaRepositoryImpl : PizzaRepository {
    override fun getPizzaOfTheDay(): Pizza {
        println("Obteniendo pizza desde el servidor...")
        return Pizza(type = "Pepperoni", size = "Grande", price = 180.0)
    }
}