package com.example.shopingcart.data.repository.remote.details

import android.util.Log
import com.example.shopingcart.data.datasource.remote.ApiHelperImpl
import com.example.shopingcart.data.datasource.remote.ApiService
import com.example.shopingcart.data.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class DetailRepositoryImpl @Inject constructor(val apiHelperImpl: ApiHelperImpl) : DetailRepository {
    override fun getProduct(pid: Int): Flow<Product?> = flow {
        Log.d("53647586987_2","pid ${pid}")
        val result = apiHelperImpl.getProduct(pid)
        Log.d("53647586987_3","pid ${pid}")
        if(result.isSuccessful){
            val product = result.body()
            emit(product)
        }
        else{
            throw Exception("Failed to fetch product")
        }

    }.flowOn(Dispatchers.IO)

}