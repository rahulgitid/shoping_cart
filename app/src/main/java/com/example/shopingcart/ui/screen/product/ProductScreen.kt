package com.example.shopingcart.ui.screen.product


import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.shopingcart.data.model.Product
import com.example.shopingcart.navigation.Destination
import com.example.shopingcart.viewModel.ProductViewModel

@Composable
fun ProductScreen(navController: NavController, cartItems:List<Product>, cartClicked: (Product, Boolean) -> Unit) {
    val productViewModel = hiltViewModel<ProductViewModel>()
    val products by productViewModel.prodcut.collectAsState()
    // var showDetialScreen by remember { mutableStateOf<Product?>(null) }
    Log.d("dfsgd4565765", "ProductScreen bloc")

    if (products.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column {
                CircularProgressIndicator()
                Text(text = "Loading...")
            }
        }
    } else {
        val cartProdIds = cartItems.map { it.id }.toSet()
      val displayProducts =  products.map { it-> it.copy(isAddedToCart = it.id in cartProdIds) }
        LazyColumn {
            items(displayProducts) { product ->
                ProductView(product, { product, isAdd ->
                    Log.d("dzfg57586786_2","updateCardItem following")
                    cartClicked(product, isAdd)
                }) { product ->
                    navController.navigate("${Destination.PRODUCT_DETAIL}/${product.id}")
                }

            }
        }
    }


}

@Composable
fun ProductItem(product: Product) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        colors = CardDefaults.outlinedCardColors(
            containerColor = Color.Red
        )

    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(text = product.title, color = Color.White)
            Text(text = "Category-  ${product.category}", color = Color.Green)
        }
    }
}