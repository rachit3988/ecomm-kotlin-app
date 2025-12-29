package com.example.ecommapp.ui.screens.home

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.ecommapp.data.network.Category
import com.example.ecommapp.data.network.Product
import com.example.ecommapp.ui.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsState()

    when {
        state.isLoading -> CircularProgressIndicator()
        else -> HomeContent(navController = navController, uiState = state)
    }
}

@Composable
fun HomeContent(
    navController: NavController,
    uiState: HomeUiState
) {


    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Icon(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(26.dp)
                        .clickable {
                            navController.navigate(
                                Routes.WISHLIST
                            )
                        },
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Wishlist"
                )
                Icon(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(26.dp)
                        .clickable { navController.navigate(Routes.CART) },
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = "Cart"
                )
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(26.dp)
                        .clickable {
                            navController.navigate(
                                Routes.PROFILE
                            )
                        })
            }

            Spacer(Modifier.height(20.dp))

            HomeSearchBar(navController)


            Spacer(Modifier.height(26.dp))

            SectionLabel("Categories")

            LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                items(uiState.categories) { category ->
                    Log.d("TAG", "HomeContent: " + uiState.categories)
                    CategoryItem(
                        category = category,
                        onCategoryClicked = { id, name ->
                            navController.navigate(Routes.CATEGORY + "/$id/$name")
                        }
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            SectionLabel("Recently Viewed")

            LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                items(uiState.recentlyViewed) { product ->
                    Log.d("TAG", "HomeContent: Most popular" + uiState.categories)

                    ProductItem(product)
                }
            }

            Spacer(Modifier.height(28.dp))

            SectionLabel("Most Popular")

            LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                items(uiState.mostPopular) { product ->
                    ProductItem(product)
                }
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
fun SectionLabel(title: String) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
fun CategoryItem(category: Category, onCategoryClicked: (Int, String) -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onCategoryClicked(category.id, category.name) }
    ) {
        AsyncImage(
            model = category.image_url,
            contentDescription = category.name,
            modifier = Modifier
                .size(80.dp)
                .background(Color.LightGray, MaterialTheme.shapes.medium),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(8.dp))
        Text(category.name, fontSize = 14.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun ProductItem(product: Product) {
    Column(
        modifier = Modifier.width(120.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if(product.image_urls != null) {
            AsyncImage(
                model = product.image_urls[0],
                contentDescription = product.name,
                modifier = Modifier
                    .size(120.dp)
                    .background(Color.LightGray, MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(product.name, fontSize = 14.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun HomeSearchBar(navController: NavController) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = MaterialTheme.shapes.extraLarge,
        tonalElevation = 4.dp,
        onClick = { navController.navigate("search") }
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = Color.Gray
            )
            Spacer(Modifier.width(10.dp))
            Text(
                text = "Search products...",
                color = Color.Gray
            )
        }
    }
}

