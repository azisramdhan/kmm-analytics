package com.azisramdhan.analytics

/**
 * Centralized analytics attribute keys.
 * 
 * This object ensures consistent naming across all platforms and prevents typos
 * when defining analytics event parameters.
 * 
 * Usage:
 * ```
 * hashMap[AnalyticAttribute.PRODUCT_NAME] = product.name
 * ```
 */
object AnalyticAttribute {
    // Product attributes
    const val PRODUCT_NAME = "product_name"
    const val PRODUCT_ID = "product_id"
    const val QUANTITY = "quantity"
    const val PRICE = "price"
    const val CURRENCY = "currency"
    const val CATEGORY = "category"
    
    // User attributes
    const val USER_ID = "user_id"
    const val USER_EMAIL = "user_email"
    const val USER_NAME = "user_name"
    const val USER_AGE = "user_age"
    
    // Screen attributes
    const val SCREEN_NAME = "screen_name"
    const val SCREEN_CLASS = "screen_class"
    const val PREVIOUS_SCREEN = "previous_screen"
    
    // Action attributes
    const val ACTION_TYPE = "action_type"
    const val ACTION_TARGET = "action_target"
    const val ACTION_RESULT = "action_result"
    
    // Time attributes
    const val TIMESTAMP = "timestamp"
    const val DURATION = "duration"
    const val SESSION_ID = "session_id"
    
    // Search attributes
    const val SEARCH_QUERY = "search_query"
    const val SEARCH_RESULTS_COUNT = "search_results_count"
    const val SEARCH_CATEGORY = "search_category"
}
