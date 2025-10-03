package com.example.shopingcart.ui.screen.product

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.shopingcart.data.model.Product


@Composable
//@Preview(heightDp = 100)
fun ProductView(product: Product, updateCardItem:(Product, Boolean)-> Unit, onProductClick: (Product) -> Unit) {

    var addedToCard by remember{ mutableStateOf(product.isAddedToCart) }
    Box(modifier = Modifier
        .fillMaxWidth()
        .padding(5.dp)) {

        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(5.dp),
            onClick = { onProductClick(product) },
            shape = RoundedCornerShape(7.dp),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 10.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Gray
            )
        ) {
            Row {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(3.dp),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        alignment = Alignment.Center,
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(product.image)
                            .crossfade(true).build(),
                        modifier = Modifier
                            .height(150.dp)
                            .aspectRatio(1f),
                        contentScale = ContentScale.Fit,
                        contentDescription = "Image"
                    )
                }

                Column(
                    modifier = Modifier
                        .height(150.dp)
                        .padding(3.dp)
                        .align(Alignment.CenterVertically),
                    verticalArrangement = Arrangement.Top
                ) {
                    Text(
                        text = product.title,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = 18.sp,
                        color = Color.White
                    )

                    Text(
                        modifier = Modifier.padding(0.dp, 5.dp, 0.dp, 0.dp),
                        text = "$${product.price}",
                        fontSize = 16.sp,
                        color = Color.Green,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        modifier = Modifier.padding(0.dp, 10.dp, 0.dp, 0.dp),
                        text = "${product.description}",
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = 14.sp,
                        color = Color.Cyan
                    )
                    if(!addedToCard) {
                        Spacer(modifier = Modifier.weight(1f))
                        Row(
                            modifier = Modifier
                                .background(
                                    color = Color.DarkGray,
                                    shape = RoundedCornerShape(5.dp)
                                )
                                .clickable(true) {
                                    product.isAddedToCart = true
                                    addedToCard = true
                                    Log.d("dzfg57586786_1","updateCardItem call")
                                    updateCardItem(product, true)
                                }) {
                            Text(
                                modifier = Modifier.padding(10.dp, 5.dp, 10.dp, 5.dp),
                                text = "Add To Cart",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontFamily = FontFamily.Serif
                            )
                        }
                    }
                }

            }

        }


    }

}