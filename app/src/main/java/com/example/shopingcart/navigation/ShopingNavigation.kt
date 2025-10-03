package com.example.shopingcart.navigation

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.toMutableStateList
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.shopingcart.ui.screen.cart.CartView
import com.example.shopingcart.ui.screen.cart.CartViewModel
import com.example.shopingcart.ui.screen.details.DetailScreen
import com.example.shopingcart.ui.screen.product.ProductScreen


@Composable
fun ShopingNavigation(navController: NavHostController, cartCountState: MutableState<Int>) {
    val cartViewModel = hiltViewModel<CartViewModel>()
    LaunchedEffect(true) {
         cartViewModel.cartCount.collect { it ->
             cartCountState.value = it
         }
     }


    NavHost(navController, Destination.PRODUCT_SCREEN) {
        composable(route = Destination.PRODUCT_SCREEN) {
            ProductScreen(navController, cartViewModel.getCartItems()) { product, isAdd ->
                Log.d("dzfg57586786_3", "updateCardItem followed ${isAdd}")
                if (isAdd) {
                    cartViewModel.updateCart(product)
                }

            }
        }

        val detailScreenrouteWithArg = "${Destination.PRODUCT_DETAIL}/{productID}"
        composable(
            route = detailScreenrouteWithArg,
            arguments = listOf(navArgument("productID") { type = NavType.IntType })
        ) { backStackEntry ->
            val productID = backStackEntry.arguments?.getInt("productID") ?: 0
            val isAdded = cartViewModel.isAddedToCart(productID)
            DetailScreen(productID,isAdded) { product, isAdd ->
                cartViewModel.updateCart(product)
            }
        }

        composable(route = Destination.CART_SCREEN){
            val carItems = cartViewModel.getCartItems().toMutableStateList()
            CartView(navController,carItems){product,isAdded ->
                if(isAdded){
                    cartViewModel.updateCart(product)
                }
                else{
                    cartViewModel.deleteProduct(product)
                }
            }
        }
    }
}