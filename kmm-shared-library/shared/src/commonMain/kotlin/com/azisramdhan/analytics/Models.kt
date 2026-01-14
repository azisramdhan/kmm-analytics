package com.azisramdhan.analytics

/**
 * Data models for analytics events.
 * 
 * These classes are shared between iOS and Android, ensuring consistent
 * data structures across platforms.
 */

/**
 * Product data model for purchase and product view events.
 */
data class Product(
    val name: String,
    val productId: String,
    val quantity: Int,
    val price: Double,
    val currency: String = "USD",
    val category: String = ""
)

/**
 * User data model for user-related events.
 */
data class UserData(
    val userId: String = "",
    val email: String = "",
    val name: String = "",
    val age: Int = 0
)

/**
 * Screen data model for screen view events.
 */
data class ScreenData(
    val screenName: String,
    val screenClass: String,
    val previousScreen: String = ""
)

/**
 * Search data model for search events.
 */
data class SearchData(
    val query: String,
    val resultsCount: Int,
    val category: String = ""
)
