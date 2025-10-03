package com.example.shopingcart.ui.screen.details

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopingcart.data.model.Product
import com.example.shopingcart.data.repository.remote.details.DetailRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(val detailRepositoryImpl: DetailRepositoryImpl): ViewModel() {

    private val _product = MutableStateFlow<Product?>(null)
    val product : StateFlow<Product?> = _product


    suspend fun getProduct(pid : Int){
        Log.d("53647586987_0","pid ${pid}")
        viewModelScope.launch {
            detailRepositoryImpl.getProduct(pid).collect { prod ->
                Log.d("53647586987_1","pid ${prod?.id}")
                _product.value = prod
            }
        }
    }
}