package com.example.shopingcart.ui.screen.details

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import coil3.size.Scale
import com.example.shopingcart.data.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel


@Composable
fun DetailScreen(proID: Int, isAdded: Boolean, updateCardItem:(Product, Boolean)-> Unit){

    val detailViewModel = hiltViewModel<DetailViewModel>()
    val product by detailViewModel.product.collectAsState()
    val pagerState = rememberPagerState {10}

    var isAddedToCart by remember { mutableStateOf(isAdded) }

    LaunchedEffect(true) {
        detailViewModel.getProduct(proID)
    }

    if(product==null){
        Box(modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center){
            Column {
                CircularProgressIndicator()
                Text(text = "Loading...")
            }
        }

    }

else {
        Column {
            Row(
                modifier = Modifier.background(color = Color.Gray).padding(10.dp)
            ) {
                HorizontalPager(pagerState) { page ->
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(product?.image)
                            .crossfade(true).build(),
                        contentDescription = "Product Image",
                        modifier = Modifier.fillMaxWidth().height(200.dp),

                    )
                }
            }
            Column(
                modifier = Modifier.fillMaxSize().background(color = Color.DarkGray).padding(10.dp)
            ) {
                 Text(
                     text = "${product?.title}",
                     fontSize = 24.sp,
                     fontWeight = FontWeight.Bold,
                     color = Color.White
                     )

                Text(
                    modifier = Modifier.padding(0.dp,10.dp,0.dp,0.dp),
                    text = "$${product?.price}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Green
                )

                Text(
                    modifier = Modifier.padding(0.dp,15.dp,0.dp,0.dp),
                    text = "${product?.description}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color.Cyan,
                    style = TextStyle(letterSpacing = 0.03.em, lineHeight = 1.5.em)
                )

                if(!isAddedToCart){
                Spacer(modifier = Modifier.weight(1f))
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center) {
                    Box(
                        modifier = Modifier.size(100.dp, 40.dp)
                            .background(color = Color.Gray, shape = RoundedCornerShape(5.dp))
                            .clickable(true) {
                                isAddedToCart = true
                                product?.let { updateCardItem(it, true) }
                            }, contentAlignment = Alignment.Center
                    ) {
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