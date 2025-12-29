package com.example.ecommapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController
) {
    var query by remember { mutableStateOf(TextFieldValue("")) }

    val dummyProducts = remember {
        listOf(
            ProductFake(1, "Nike Sneakers", "1499", "https://picsum.photos/250?random=1"),
            ProductFake(2, "Adidas Shoes", "1999", "https://picsum.photos/250?random=2"),
            ProductFake(3, "Puma Sports Tee", "699", "https://picsum.photos/250?random=3"),
            ProductFake(4, "Apple Watch Series", "29999", "https://picsum.photos/250?random=4"),
            ProductFake(5, "Boat Headphones", "1299", "https://picsum.photos/250?random=5"),
            ProductFake(6, "Galaxy Buds", "5999", "https://picsum.photos/250?random=6")
        )
    }

    val results = remember(query.text) {
        if (query.text.isEmpty()) emptyList()
        else dummyProducts.filter { it.name.contains(query.text, true) }
    }

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }

            TextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search products...") },
                singleLine = true,
                shape = MaterialTheme.shapes.extraLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            )
        }

        Spacer(Modifier.height(16.dp))

        if (query.text.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Start typing to search…", color = Color.Gray)
            }
            return
        }

        if (results.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No matching products found!", color = Color.Gray)
            }
            return
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(results) { product ->
                SearchProductCard(product) {
                    navController.navigate("product_details/${product.id}")
                }
            }
        }
    }
}

@Composable
fun SearchProductCard(
    product: ProductFake,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        tonalElevation = 6.dp,
        modifier = Modifier
            .height(240.dp)
            .fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(10.dp)
        ) {

            Image(
                painter = rememberAsyncImagePainter(product.image),
                contentDescription = product.name,
                modifier = Modifier
                    .height(140.dp)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Text(
                product.name,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1
            )
            Spacer(Modifier.height(4.dp))

            Text(
                text = "₹${product.price}",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

data class ProductFake(
    val id: Int,
    val name: String,
    val price: String,
    val image: String
)

