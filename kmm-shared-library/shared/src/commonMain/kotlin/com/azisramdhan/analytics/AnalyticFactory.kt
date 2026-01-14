package com.azisramdhan.analytics

/**
 * Factory object for creating analytics events.
 * 
 * This factory provides convenient methods to create properly typed analytics events.
 * Each method returns a specific AnalyticEvent type with the correct parameters.
 * 
 * Usage:
 * ```
 * // Android
 * val event = AnalyticFactory.onProductView(product)
 * 
 * // iOS
 * let event = AnalyticFactory().onProductView(attributes: product)
 * ```
 */
object AnalyticFactory {
    
    /**
     * Create a product view event.
     * 
     * @param attributes Product information
     * @return ProductView event ready to be tracked
     */
    fun onProductView(attributes: Product): AnalyticEvent.ProductView {
        return AnalyticEvent.ProductView(
            attributes = Product(
                name = attributes.name,
                productId = attributes.productId,
                quantity = attributes.quantity,
                price = attributes.price,
                currency = attributes.currency,
                category = attributes.category
            )
        )
    }
    
    /**
     * Create a purchase event.
     * 
     * @param attributes Product purchase information
     * @return Purchase event ready to be tracked
     */
    fun onPurchase(attributes: Product): AnalyticEvent.Purchase {
        return AnalyticEvent.Purchase(
            attributes = Product(
                name = attributes.name,
                productId = attributes.productId,
                quantity = attributes.quantity,
                price = attributes.price,
                currency = attributes.currency,
                category = attributes.category
            )
        )
    }
    
    /**
     * Create an add to cart event.
     * 
     * @param attributes Product information
     * @return AddToCart event ready to be tracked
     */
    fun onAddToCart(attributes: Product): AnalyticEvent.AddToCart {
        return AnalyticEvent.AddToCart(
            attributes = Product(
                name = attributes.name,
                productId = attributes.productId,
                quantity = attributes.quantity,
                price = attributes.price,
                currency = attributes.currency,
                category = attributes.category
            )
        )
    }
    
    /**
     * Create a remove from cart event.
     * 
     * @param attributes Product information
     * @return RemoveFromCart event ready to be tracked
     */
    fun onRemoveFromCart(attributes: Product): AnalyticEvent.RemoveFromCart {
        return AnalyticEvent.RemoveFromCart(
            attributes = Product(
                name = attributes.name,
                productId = attributes.productId,
                quantity = attributes.quantity,
                price = attributes.price,
                currency = attributes.currency,
                category = attributes.category
            )
        )
    }
    
    /**
     * Create a screen view event.
     * 
     * @param attributes Screen information
     * @return ScreenView event ready to be tracked
     */
    fun onScreenView(attributes: ScreenData): AnalyticEvent.ScreenView {
        return AnalyticEvent.ScreenView(
            attributes = ScreenData(
                screenName = attributes.screenName,
                screenClass = attributes.screenClass,
                previousScreen = attributes.previousScreen
            )
        )
    }
    
    /**
     * Create a search event.
     * 
     * @param attributes Search information
     * @return Search event ready to be tracked
     */
    fun onSearch(attributes: SearchData): AnalyticEvent.Search {
        return AnalyticEvent.Search(
            attributes = SearchData(
                query = attributes.query,
                resultsCount = attributes.resultsCount,
                category = attributes.category
            )
        )
    }
    
    /**
     * Create a user signup event.
     * 
     * @param attributes User information
     * @return UserSignUp event ready to be tracked
     */
    fun onUserSignUp(attributes: UserData): AnalyticEvent.UserSignUp {
        return AnalyticEvent.UserSignUp(
            attributes = UserData(
                userId = attributes.userId,
                email = attributes.email,
                name = attributes.name,
                age = attributes.age
            )
        )
    }
    
    /**
     * Create a user login event.
     * 
     * @param attributes User information
     * @return UserLogin event ready to be tracked
     */
    fun onUserLogin(attributes: UserData): AnalyticEvent.UserLogin {
        return AnalyticEvent.UserLogin(
            attributes = UserData(
                userId = attributes.userId,
                email = attributes.email,
                name = attributes.name,
                age = attributes.age
            )
        )
    }
    
    /**
     * Create a user logout event.
     * 
     * @param attributes User information
     * @return UserLogout event ready to be tracked
     */
    fun onUserLogout(attributes: UserData): AnalyticEvent.UserLogout {
        return AnalyticEvent.UserLogout(
            attributes = UserData(
                userId = attributes.userId,
                email = attributes.email,
                name = attributes.name,
                age = attributes.age
            )
        )
    }
    
    /**
     * Create a custom event.
     * 
     * @param eventName Name of the event
     * @param attributes Custom parameters
     * @return CustomEvent ready to be tracked
     */
    fun onCustomEvent(eventName: String, attributes: HashMap<String, Any>): AnalyticEvent.CustomEvent {
        return AnalyticEvent.CustomEvent(
            eventName = eventName,
            attributes = attributes
        )
    }
}
