package com.example.shopingcart.data.repository.remote.product

import com.example.shopingcart.data.datasource.remote.ApiHelperImpl
import com.example.shopingcart.data.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class ProductRepoImpl @Inject constructor(private val apiHelperImpl: ApiHelperImpl): ProductRepository {
    override suspend fun getProduct(): Flow<List<Product>> = flow{
         val response = apiHelperImpl.getProducts()
        if(response.isSuccessful()){
            emit(response.body()?:emptyList())
        }
        else{
            throw Exception("Failed to fetch products")
        }
    }.flowOn(Dispatchers.IO)
}