package com.example.pizzeria.ui
import androidx.lifecycle.ViewModel
import com.example.pizzeria.domain.usecase.GetPizzaUseCase
import com.example.pizzeria.domain.model.Pizza
import com.example.pizzeria.data.repository.PizzaRepositoryImpl

class PizzaViewModel : ViewModel() {
    private val getPizzaUseCase = GetPizzaUseCase(PizzaRepositoryImpl())

    fun getPizzaOfTheDay(): Pizza = getPizzaUseCase.execute()
}
