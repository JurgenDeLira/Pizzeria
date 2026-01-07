package com.example.pizzeria.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeria.data.local.entity.CartItemEntity
import com.example.pizzeria.data.repository.CartRepositoryImpl
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CartViewModel(private val repository: CartRepositoryImpl) : ViewModel() {

    val cartItems: StateFlow<List<CartItemEntity>> =
        repository.observeCart().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val cartCount: StateFlow<Int> =
        cartItems.map { list -> list.sumOf { it.quantity } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun addPizza(name: String, price: Double) = viewModelScope.launch {
        repository.addPizza(name, price)
    }

    fun incrementQuantity(id: Long) = viewModelScope.launch {
        repository.incrementQuantity(id)
    }

    fun decrementQuantity(id: Long) = viewModelScope.launch {
        repository.decrementQuantity(id)
    }

    fun removeItem(id: Long) = viewModelScope.launch {
        repository.removeItem(id)
    }

    fun clearCart() = viewModelScope.launch {
        repository.clearCart()
    }
}