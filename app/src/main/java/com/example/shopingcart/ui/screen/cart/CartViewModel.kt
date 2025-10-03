package com.example.shopingcart.ui.screen.cart

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel
import com.example.shopingcart.data.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(): ViewModel() {
    private val _cartData = mutableMapOf<Int,Product>()
    private val _cartCount = MutableStateFlow(0)
    val cartCount: StateFlow<Int> = _cartCount.asStateFlow()


    fun updateCart(product: Product){
        product.quantity++
     _cartData.put(product.id,product)
     updateCartCount()
    }

    fun deleteProduct(product: Product){
        val prod  = _cartData.get(product.id)
        prod?.let {
            it.quantity--
            if(it.quantity==0){
             _cartData.remove(it.id)
            }
        }
        updateCartCount()
    }

    fun updateCartCount(){
        var count = 0;
     _cartData.map { it-> count = count+it.value.quantity}
        Log.d("dzfg57586786_4"," count ${count}");
        _cartCount.value = count
    }

    fun getCartItems(): List<Product>{
        return _cartData.values.toList()
    }

    fun isAddedToCart(pid:Int): Boolean{
        return _cartData.contains(pid)
    }


}