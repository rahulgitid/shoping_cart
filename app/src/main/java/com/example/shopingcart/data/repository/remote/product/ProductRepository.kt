package com.example.shopingcart.data.repository.remote.product

import com.example.shopingcart.data.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProduct(): Flow<List<Product>>
}