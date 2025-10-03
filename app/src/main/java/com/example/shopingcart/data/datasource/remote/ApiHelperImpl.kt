package com.example.shopingcart.data.datasource.remote

import com.example.shopingcart.data.model.Product
import retrofit2.Response
import javax.inject.Inject

class ApiHelperImpl @Inject constructor(private val apiService: ApiService) : ApiHelper {
    override suspend fun getProducts() = apiService.getProducts()
    override suspend fun getProduct(pid:Int) = apiService.getProduct(pid)

}