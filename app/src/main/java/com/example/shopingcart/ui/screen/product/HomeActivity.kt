package com.example.shopingcart.ui.screen.product

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.shopingcart.navigation.Destination
import com.example.shopingcart.navigation.ShopingNavigation
import com.piashcse.hilt_mvvm_compose_movie.ui.theme.HiltMVVMComposeShopingTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class HomeActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val currentBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = currentBackStackEntry?.destination?.route
            var cartCountState = remember { mutableStateOf(0) }


            val isProductDetailScreen = currentRoute?.startsWith(Destination.PRODUCT_DETAIL) == true
            val isProductListScreen = currentRoute == Destination.PRODUCT_SCREEN
            val isCartScreen = currentRoute == Destination.CART_SCREEN
            val showBackButton = !isProductListScreen && currentRoute != null

            val currentTitle = when {
                isProductDetailScreen -> "Product Detail"
                isProductListScreen -> "Products"
                else -> "Shoping Cart"

            }

            HiltMVVMComposeShopingTheme {
                Scaffold(topBar = {
                    TopAppBar(
                        title = { Text("${currentTitle}") },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                            titleContentColor = Color.White
                        ),
                        navigationIcon = {
                            if (showBackButton) {
                                IconButton(onClick = { navController.navigateUp() }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back",
                                        tint = Color.White,
                                    )
                                }
                            }
                        },
                        actions = {

                            IconButton(onClick = {
                                if (!isCartScreen) {
                                    navController.navigate(Destination.CART_SCREEN)
                                }
                            }) {
                                BadgedBox(badge = {
                                    if (cartCountState.value != 0) {
                                        Badge {
                                            Text(
                                                text = "${cartCountState.value}",
                                                color = Color.White,
                                                fontSize = 8.sp
                                            )
                                        }
                                    }
                                }) {
                                    Icon(
                                        imageVector = Icons.Filled.ShoppingCart,
                                        contentDescription = "Cart",
                                        tint = Color.Green
                                    )
                                }

                            }
                        }
                    )

                })

                { padding ->
                    Box(Modifier.padding(padding)) {
                        ShopingNavigation(navController, cartCountState)
                    }

                }

            }

        }
    }
}