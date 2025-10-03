package com.example.shopingcart.data.datasource.remote

import com.example.shopingcart.data.model.Product
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("products")
    suspend fun getProducts() : Response<List<Product>>

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int) : Response<Product>
}