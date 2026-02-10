package com.example.recyclerview.model

/**
 * Модель данных для гаджета
 */
data class Product(
    val id: Int,
    val title: String,
    val brand: String,
    val description: String,
    val specs: String,
    val price: Double,
    val rating: Double,
    val stockCount: Int
)
