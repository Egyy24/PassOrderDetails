package com.example.passorderdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun OrderDetailsScreen(
    productName: String,
    quantity: Int,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFF9800)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Order Details",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFFFFFFFF),
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Text(
            text = "Product Name: $productName",
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFFFFFFFF),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Quantity: $quantity",
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFFFFFFFF),
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = onBackClick,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text(
                text = "Back",
        )
        }
    }
}