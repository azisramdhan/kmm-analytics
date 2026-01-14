package com.azisramdhan.analytics

/**
 * Sealed class hierarchy for all analytics events.
 * 
 * Each event type is a data class that contains:
 * - eventName: The name of the event to be sent to analytics SDK
 * - attributes: Type-safe data model containing event parameters
 * 
 * This structure provides:
 * - Type safety at compile time
 * - Exhaustive when expressions
 * - Clear event documentation
 * - Consistent event naming
 */
sealed class AnalyticEvent {
    
    /**
     * Event fired when user views a product.
     * 
     * Example usage:
     * ```
     * val product = Product(
     *     name = "Premium Headphones",
     *     productId = "PROD-123",
     *     quantity = 1,
     *     price = 299.99
     * )
     * val event = AnalyticEvent.ProductView(attributes = product)
     * ```
     */
    data class ProductView(
        val eventName: String = "product_view",
        val attributes: Product
    ) : AnalyticEvent()
    
    /**
     * Event fired when user completes a purchase.
     */
    data class Purchase(
        val eventName: String = "purchase",
        val attributes: Product
    ) : AnalyticEvent()
    
    /**
     * Event fired when user adds item to cart.
     */
    data class AddToCart(
        val eventName: String = "add_to_cart",
        val attributes: Product
    ) : AnalyticEvent()
    
    /**
     * Event fired when user removes item from cart.
     */
    data class RemoveFromCart(
        val eventName: String = "remove_from_cart",
        val attributes: Product
    ) : AnalyticEvent()
    
    /**
     * Event fired when user views a screen.
     */
    data class ScreenView(
        val eventName: String = "screen_view",
        val attributes: ScreenData
    ) : AnalyticEvent()
    
    /**
     * Event fired when user performs a search.
     */
    data class Search(
        val eventName: String = "search",
        val attributes: SearchData
    ) : AnalyticEvent()
    
    /**
     * Event fired when user signs up.
     */
    data class UserSignUp(
        val eventName: String = "user_signup",
        val attributes: UserData
    ) : AnalyticEvent()
    
    /**
     * Event fired when user logs in.
     */
    data class UserLogin(
        val eventName: String = "user_login",
        val attributes: UserData
    ) : AnalyticEvent()
    
    /**
     * Event fired when user logs out.
     */
    data class UserLogout(
        val eventName: String = "user_logout",
        val attributes: UserData
    ) : AnalyticEvent()
    
    /**
     * Generic event for custom tracking.
     * Use this when you need a quick event without creating a new sealed class.
     */
    data class CustomEvent(
        val eventName: String,
        val attributes: HashMap<String, Any>
    ) : AnalyticEvent()
}
