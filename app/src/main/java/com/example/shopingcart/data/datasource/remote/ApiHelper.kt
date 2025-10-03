package com.example.shopingcart.data.datasource.remote

import com.example.shopingcart.data.model.Product
import kotlinx.coroutines.flow.Flow
import retrofit2.Response

interface ApiHelper {

     suspend fun getProducts(): Response<List<Product>>
     suspend fun getProduct(pid:Int): Response<Product>
}