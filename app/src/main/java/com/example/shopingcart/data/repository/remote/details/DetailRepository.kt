package com.example.shopingcart.data.repository.remote.details

import com.example.shopingcart.data.model.Product
import kotlinx.coroutines.flow.Flow

interface DetailRepository {

    fun getProduct(pid: Int) : Flow<Product?>
}