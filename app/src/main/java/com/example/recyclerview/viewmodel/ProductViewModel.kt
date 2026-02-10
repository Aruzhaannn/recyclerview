package com.example.recyclerview.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.recyclerview.model.Product

class ProductViewModel : ViewModel() {

    private val allProducts = listOf(
        Product(1, "iPhone 15 Pro Max", "Apple", "The most powerful iPhone ever with titanium design and A17 Pro chip.", "256GB, Blue Titanium", 1199.0, 4.9, 150),
        Product(2, "Galaxy S24 Ultra", "Samsung", "AI-powered smartphone with 200MP camera and built-in S Pen.", "512GB, Titanium Gray", 1299.0, 4.8, 200),
        Product(3, "MacBook Pro 14", "Apple", "Unbelievable performance with M3 Pro chip and Liquid Retina XDR display.", "16GB RAM, 512GB SSD", 1999.0, 4.9, 85),
        Product(4, "Sony WH-1000XM5", "Sony", "Industry-leading noise cancellation and magnificent sound quality.", "Wireless, Over-ear, Silver", 399.0, 4.7, 320),
        Product(5, "iPad Air M2", "Apple", "Powerful and versatile tablet with M2 chip and support for Apple Pencil Pro.", "128GB, Space Gray", 599.0, 4.8, 120),
        Product(6, "PlayStation 5 Slim", "Sony", "The latest version of the world's most popular gaming console.", "1TB, Digital Edition", 449.0, 4.9, 500),
        Product(7, "Apple Watch Ultra 2", "Apple", "The most rugged and capable Apple Watch for athletes and adventurers.", "Titanium Case, Indigo Loop", 799.0, 4.8, 65),
        Product(8, "Pixel 8 Pro", "Google", "The all-pro phone with the best Google camera and powerful AI.", "128GB, Porcelain", 999.0, 4.6, 110),
        Product(9, "Nintendo Switch OLED", "Nintendo", "Vibrant OLED screen for a better handheld gaming experience.", "64GB, Neon Blue/Red", 349.0, 4.8, 450),
        Product(10, "Kindle Paperwhite", "Amazon", "The best e-reader with 6.8\" display and adjustable warm light.", "16GB, Black", 149.0, 4.7, 800),
        Product(11, "GoPro HERO12 Black", "GoPro", "Best-in-class image quality with 5.3K video and HDR.", "Waterproof, HyperSmooth 6.0", 399.0, 4.5, 210),
        Product(12, "DJI Mini 4 Pro", "DJI", "Mini-sized drone with big performance and omnidirectional obstacle sensing.", "RC 2 Controller Included", 959.0, 4.9, 45)
    )

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    init {
        _products.value = allProducts
    }

    fun filterByPrice() {
        _products.value = allProducts.sortedBy { it.price }
    }

    fun filterByRating() {
        _products.value = allProducts.sortedByDescending { it.rating }
    }

    fun resetFilter() {
        _products.value = allProducts
    }
}
