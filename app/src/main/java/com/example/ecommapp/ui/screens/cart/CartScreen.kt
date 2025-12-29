package com.example.ecommapp.ui.screens.cart

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.ecommapp.data.model.CartItem
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.ecommapp.ui.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    viewModel: CartViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.checkoutSuccess) {
        uiState.checkoutSuccess?.let { response ->
            navController.navigate(
                Routes.ORDER_CONFIRMATION +
                        "/${response.order_id}/${response.total_amount}"
            ) {
                popUpTo(Routes.CART) { inclusive = true }
            }
            viewModel.clearCheckoutState()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Cart") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },

        bottomBar = {
            BottomBarCheckout(total = uiState.totalAmount, viewModel = viewModel)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (uiState.items.isEmpty()) {
                EmptyCartView()
            } else {
                CartItemList(
                    items = uiState.items,
                    onQuantityIncrease = { viewModel.increaseQuantity(it) },
                    onQuantityDecrease = { viewModel.decreaseQuantity(it) },
                    onRemove = { viewModel.removeItem(it) }
                )

                ExpandableAddressSection()
                ExpandablePaymentSection()
            }

        }
    }
}

@Composable
fun CartItemList(
    items: List<CartItem>,
    onQuantityIncrease: (Int) -> Unit,
    onQuantityDecrease: (Int) -> Unit,
    onRemove: (Int) -> Unit
) {
    Column {
        items.forEach { item ->
            CartItemRow(
                item = item,
                onIncrease = { onQuantityIncrease(item.id) },
                onDecrease = { onQuantityDecrease(item.id) },
                onRemove = { onRemove(item.id) }
            )
            Divider()
        }
        Spacer(Modifier.height(90.dp))
    }
}


@Composable
fun CartItemRow(
    item: CartItem,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.imageUrl,
            contentDescription = item.name,
            modifier = Modifier
                .size(90.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "₹${item.price}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(8.dp))

            QuantitySelectorCart(
                quantity = item.quantity,
                onDecrease = onDecrease,
                onIncrease = onIncrease
            )
        }

        IconButton(onClick = onRemove) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Remove"
            )
        }
    }
}

@Composable
fun QuantitySelectorCart(
    quantity: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(Color(0xFFF1F1F1), RoundedCornerShape(8.dp))
    ) {
        TextButton(onClick = onDecrease) {
            Text("-", fontWeight = FontWeight.Bold)
        }

        Text(
            quantity.toString(),
            modifier = Modifier.padding(horizontal = 6.dp)
        )

        TextButton(onClick = onIncrease) {
            Text("+", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun BottomBarCheckout(
    total: Double,
    viewModel: CartViewModel
) {
    BottomAppBar(
        modifier = Modifier.height(80.dp),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Total: ₹${total.toInt()}",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = { viewModel.checkout() },
                modifier = Modifier.height(55.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Checkout")
            }
        }
    }
}

@Composable
fun EmptyCartView() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Your cart is empty 😔",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpandableAddressSection() {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        onClick = { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Delivery Address",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null
                )
            }

            AnimatedVisibility(expanded) {

                Column {
                    Spacer(Modifier.height(10.dp))

                    Text(
                        "Rachit Sharma\nSector 62, Noida\nUttar Pradesh - 201301",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(12.dp))

                    TextButton(onClick = { /* TODO Change Address */ }) {
                        Text("Change Address")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpandablePaymentSection() {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        onClick = { expanded = !expanded }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Payment Method",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null
                )
            }

            AnimatedVisibility(expanded) {

                Column {
                    Spacer(Modifier.height(10.dp))

                    Text(
                        "UPI (Google Pay)",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(12.dp))

                    TextButton(onClick = { /* TODO Change Payment */ }) {
                        Text("Change Payment Method")
                    }
                }
            }
        }
    }
}



