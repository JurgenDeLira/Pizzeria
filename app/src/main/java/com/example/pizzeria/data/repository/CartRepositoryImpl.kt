package com.example.pizzeria.data.repository


import com.example.pizzeria.data.local.dao.CartDao
import com.example.pizzeria.data.local.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow

class CartRepositoryImpl(private val dao: CartDao) {

    fun observeCart(): Flow<List<CartItemEntity>> = dao.observeCart()

    suspend fun addPizza(name: String, price: Double) {
        val existing = dao.findByName(name)
        if (existing != null) {
            dao.upsert(existing.copy(quantity = existing.quantity + 1))
        } else {
            dao.upsert(CartItemEntity(pizzaName = name, unitPrice = price, quantity = 1))
        }
    }

    suspend fun incrementQuantity(id: Long) {
        dao.findById(id)?.let { dao.upsert(it.copy(quantity = it.quantity + 1)) }
    }

    suspend fun decrementQuantity(id: Long) {
        dao.findById(id)?.let { entity ->
            val updated = entity.quantity - 1
            if (updated > 0) dao.upsert(entity.copy(quantity = updated))
            else dao.delete(entity)
        }
    }

    suspend fun removeItem(id: Long) {
        dao.findById(id)?.let { dao.delete(it) }
    }

    suspend fun clearCart() = dao.clear()
}