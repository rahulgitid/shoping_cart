package com.example.shopingcart.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopingcart.data.model.Product
import com.example.shopingcart.data.repository.remote.product.ProductRepoImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(private val productRespoImpl: ProductRepoImpl) : ViewModel() {

    private val _product = MutableStateFlow<List<Product>>(emptyList())
    val prodcut = _product.asStateFlow()

    init {
        fetchProduct()
    }

    fun fetchProduct(){
        viewModelScope.launch {
            productRespoImpl.getProduct()
                .catch {e-> Log.d("TAG", "fetchProduct: ${e.message}") }
                .collect {
                    _product.value = it
                }
        }
    }

}