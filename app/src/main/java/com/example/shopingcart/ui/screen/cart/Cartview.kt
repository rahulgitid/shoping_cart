package com.example.shopingcart.ui.screen.cart

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.shopingcart.data.model.Product



@Composable
fun CartView(
    navController: NavController,
    cartItems: SnapshotStateList<Product>,
    updateProduct: (product: Product, isAdded: Boolean) -> Unit
) {

    if(cartItems.size==0){
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Cart is empty") }
    }

else {
        Box(
            modifier = Modifier
                .background(color = Color.Gray)
                .padding(10.dp)
        ) {
            Log.d("call again ", "${cartItems.size}")
            LazyColumn {
                items(cartItems, key = { itm -> itm.id }) { prod ->
                    CartItem(
                        prod,
                        { item ->
                            // item.quantity++
                            updateProduct(item, true)
                        },
                        { item ->
                            // item.quantity--
                            updateProduct(item, false)
                            if (item.quantity == 0) {
                                cartItems.remove(item)
                            }

                        }
                    )
                }
            }
        }
    }
}


@Composable
fun CartItem(
    product: Product,
    onIncrement: (Product) -> Unit,
    onDecrement: (Product) -> Unit) {
    var quant by remember { mutableStateOf(product.quantity) }
    Log.d("sfg546758766","CartItem ${product.quantity}")
    ElevatedCard(
        modifier = Modifier.padding(5.dp),
        elevation = CardDefaults.elevatedCardElevation(),
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray,
        )
    ) {
        Box(modifier = Modifier.padding(10.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                ,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(modifier = Modifier
                    .size(50.dp, 50.dp)
                    .padding(0.dp, 0.dp, 10.dp, 0.dp),
                    contentAlignment = Alignment.Center) {
                    AsyncImage(
                        model = product.image,
                        contentScale = ContentScale.Crop ,
                        contentDescription = "",
                    )
                }

                Column(modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 0.dp)) {
                    Text(
                        text = product.title, fontSize = 12.sp,
                        color = Color.White, fontWeight = FontWeight.Medium,
                        maxLines = 1, overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        modifier = Modifier.padding(0.dp, 5.dp, 0.dp, 0.dp),
                        text = "${product.price}",
                        fontSize = 16.sp,
                        color = Color.Yellow,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End) {
                        QuantitySelector(
                            quant,
                            {
                                quant++
                                onIncrement(product)},
                            {
                                quant--
                                onDecrement(product)}
                        )
                    }

                }
            }
        }
    }


}


@Composable
fun QuantitySelector(
    qunatity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit) {
    Row {
        ElevatedButton(
            onClick = {
                onIncrement()
            },
            modifier = Modifier.size(30.dp, 25.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Green,
            ),
            shape = RoundedCornerShape(5.dp, 0.dp, 0.dp, 5.dp),
            contentPadding = PaddingValues(3.dp)
        ) { Text(text = "+", fontWeight = FontWeight.Bold, color = Color.Black) }
        Box(
            modifier = Modifier
                .size(50.dp, 25.dp)
                .padding(1.dp, 0.dp, 1.dp, 0.dp)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) { Text(text = "${qunatity}", fontWeight = FontWeight.Bold, color = Color.Black) }
        ElevatedButton(
            onClick = {
                if (qunatity != 0) {
                    onDecrement()
                }
            },
            modifier = Modifier.size(30.dp, 25.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
            ),
            shape = RoundedCornerShape(0.dp, 5.dp, 5.dp, 0.dp),
            contentPadding = PaddingValues(3.dp)
        ) { Text(text = "-", fontWeight = FontWeight.Bold, color = Color.White) }

    }
}