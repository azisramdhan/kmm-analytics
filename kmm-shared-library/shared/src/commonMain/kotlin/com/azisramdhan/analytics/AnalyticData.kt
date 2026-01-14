package com.azisramdhan.analytics

/**
 * Analytics data mapping utilities.
 * 
 * This file contains functions that convert typed event models into HashMap
 * format suitable for analytics SDK consumption.
 * 
 * The mapping ensures:
 * - Consistent key names across platforms
 * - Type safety in shared code
 * - Easy conversion to platform-specific formats
 */

/**
 * Main function to convert any AnalyticEvent to HashMap.
 * 
 * This is the primary function both platforms will call.
 * It uses Kotlin's when expression to handle all event types.
 * 
 * @param event The analytics event to convert
 * @return HashMap containing event parameters
 */
fun getAnalyticAttributes(event: AnalyticEvent): HashMap<String, Any> {
    return when (event) {
        is AnalyticEvent.ProductView -> getAnalyticProduct(event.attributes)
        is AnalyticEvent.Purchase -> getAnalyticProduct(event.attributes)
        is AnalyticEvent.AddToCart -> getAnalyticProduct(event.attributes)
        is AnalyticEvent.RemoveFromCart -> getAnalyticProduct(event.attributes)
        is AnalyticEvent.ScreenView -> getAnalyticScreen(event.attributes)
        is AnalyticEvent.Search -> getAnalyticSearch(event.attributes)
        is AnalyticEvent.UserSignUp -> getAnalyticUser(event.attributes)
        is AnalyticEvent.UserLogin -> getAnalyticUser(event.attributes)
        is AnalyticEvent.UserLogout -> getAnalyticUser(event.attributes)
        is AnalyticEvent.CustomEvent -> event.attributes
    }
}

/**
 * Convert Product model to HashMap.
 * 
 * @param product Product data model
 * @return HashMap with product attributes
 */
fun getAnalyticProduct(product: Product): HashMap<String, Any> {
    val hashMap = HashMap<String, Any>()
    hashMap.apply {
        this[AnalyticAttribute.PRODUCT_NAME] = product.name
        this[AnalyticAttribute.PRODUCT_ID] = product.productId
        this[AnalyticAttribute.QUANTITY] = product.quantity
        this[AnalyticAttribute.PRICE] = product.price
        this[AnalyticAttribute.CURRENCY] = product.currency
        if (product.category.isNotEmpty()) {
            this[AnalyticAttribute.CATEGORY] = product.category
        }
    }
    return hashMap
}

/**
 * Convert UserData model to HashMap.
 * 
 * @param user User data model
 * @return HashMap with user attributes
 */
fun getAnalyticUser(user: UserData): HashMap<String, Any> {
    val hashMap = HashMap<String, Any>()
    hashMap.apply {
        if (user.userId.isNotEmpty()) {
            this[AnalyticAttribute.USER_ID] = user.userId
        }
        if (user.email.isNotEmpty()) {
            this[AnalyticAttribute.USER_EMAIL] = user.email
        }
        if (user.name.isNotEmpty()) {
            this[AnalyticAttribute.USER_NAME] = user.name
        }
        if (user.age > 0) {
            this[AnalyticAttribute.USER_AGE] = user.age
        }
    }
    return hashMap
}

/**
 * Convert ScreenData model to HashMap.
 * 
 * @param screen Screen data model
 * @return HashMap with screen attributes
 */
fun getAnalyticScreen(screen: ScreenData): HashMap<String, Any> {
    val hashMap = HashMap<String, Any>()
    hashMap.apply {
        this[AnalyticAttribute.SCREEN_NAME] = screen.screenName
        this[AnalyticAttribute.SCREEN_CLASS] = screen.screenClass
        if (screen.previousScreen.isNotEmpty()) {
            this[AnalyticAttribute.PREVIOUS_SCREEN] = screen.previousScreen
        }
    }
    return hashMap
}

/**
 * Convert SearchData model to HashMap.
 * 
 * @param search Search data model
 * @return HashMap with search attributes
 */
fun getAnalyticSearch(search: SearchData): HashMap<String, Any> {
    val hashMap = HashMap<String, Any>()
    hashMap.apply {
        this[AnalyticAttribute.SEARCH_QUERY] = search.query
        this[AnalyticAttribute.SEARCH_RESULTS_COUNT] = search.resultsCount
        if (search.category.isNotEmpty()) {
            this[AnalyticAttribute.SEARCH_CATEGORY] = search.category
        }
    }
    return hashMap
}
