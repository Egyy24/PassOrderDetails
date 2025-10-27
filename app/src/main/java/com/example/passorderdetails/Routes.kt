package com.example.passorderdetails

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
data class OrderDetails(
    val productName: String,
    val quantity: Int
)