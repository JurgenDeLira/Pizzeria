package com.example.pizzeria.domain.repository

import com.example.pizzeria.domain.model.Pizza

interface PizzaRepository {
    fun getPizzaOfTheDay(): Pizza
    fun getAllPizzas(): List<Pizza>
}