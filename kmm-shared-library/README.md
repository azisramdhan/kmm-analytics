# KMM Shared Analytics Library

Shared analytics module based on the article: [Cross-Platform Analytics Made Easy with KMM](https://medium.com/@alfatih.me/cross-platform-analytics-made-easy-with-kmm-a5a15e857a8b)

This module provides type-safe analytics events that compile to Android (.aar) and iOS (.xcframework).

## Prerequisites

- JDK 11 or higher
- Gradle 8.0+
- For iOS builds: macOS with Xcode 14+

## Building

### For Android (.aar)

```bash
./gradlew :shared:assembleRelease
```

**Output**: `shared/build/outputs/aar/shared-release.aar`

### For iOS (.xcframework)

**For Apple Silicon Macs (M1/M2/M3):**

```bash
./gradlew :shared:assembleXCFramework
```

**For Intel Macs:**

```bash
./gradlew :shared:assembleXCFrameworkIntel
```

**Output**: `shared/build/XCFrameworks/release/shared.xcframework`

**Note**: XCFramework build requires macOS with Xcode installed. The framework includes:
- Device architecture (ARM64)
- Simulator architecture (ARM64 for Apple Silicon, x86_64 for Intel)

## Shared Code Structure

### 1. AnalyticAttribute.kt

Centralizes attribute key names to ensure consistency:

```kotlin
object AnalyticAttribute {
    const val PRODUCT_NAME = "product_name"
    const val PRODUCT_ID = "product_id"
    const val QUANTITY = "quantity"
    const val PRICE = "price"
    const val CURRENCY = "currency"
    const val CATEGORY = "category"
}
```

### 2. Models.kt

Data classes shared across platforms:

```kotlin
data class Product(
    val name: String,
    val productId: String,
    val quantity: Int,
    val price: Double,
    val currency: String = "USD",
    val category: String = ""
)

data class UserData(
    val userId: String = "",
    val email: String = "",
    val name: String = "",
    val age: Int = 0
)

data class ScreenData(
    val screenName: String,
    val screenClass: String,
    val previousScreen: String = ""
)

data class SearchData(
    val query: String,
    val resultsCount: Int,
    val category: String = ""
)
```

### 3. AnalyticEvent.kt

Sealed class defining all analytics events:

```kotlin
sealed class AnalyticEvent {
    data class ProductView(
        val eventName: String = "product_view",
        val attributes: Product
    ) : AnalyticEvent()
    
    data class Purchase(
        val eventName: String = "purchase",
        val attributes: Product
    ) : AnalyticEvent()
    
    data class AddToCart(
        val eventName: String = "add_to_cart",
        val attributes: Product
    ) : AnalyticEvent()
    
    // ... more events
}
```

### 4. AnalyticFactory.kt

Factory methods for creating events:

```kotlin
object AnalyticFactory {
    fun onProductView(attributes: Product): AnalyticEvent.ProductView {
        return AnalyticEvent.ProductView(attributes = attributes)
    }
    
    fun onPurchase(attributes: Product): AnalyticEvent.Purchase {
        return AnalyticEvent.Purchase(attributes = attributes)
    }
    
    fun onAddToCart(attributes: Product): AnalyticEvent.AddToCart {
        return AnalyticEvent.AddToCart(attributes = attributes)
    }
    
    // ... more factory methods
}
```

### 5. AnalyticData.kt

Converts events to HashMap for platform consumption:

```kotlin
fun getAnalyticAttributes(event: AnalyticEvent): HashMap<String, Any> {
    return when (event) {
        is AnalyticEvent.ProductView -> getAnalyticProduct(event.attributes)
        is AnalyticEvent.Purchase -> getAnalyticProduct(event.attributes)
        is AnalyticEvent.AddToCart -> getAnalyticProduct(event.attributes)
        // ... other cases
    }
}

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
```

## Usage Examples

### Android Example

```kotlin
import com.azisramdhan.analytics.*

// Step 1: Create the data model
val product = Product(
    name = "Premium Headphones",
    productId = "PROD-001",
    quantity = 1,
    price = 299.99,
    currency = "USD",
    category = "Electronics"
)

// Step 2: Create event using factory
val event = AnalyticFactory.onProductView(product)

// Step 3: Get attributes as HashMap
val attributes = getAnalyticAttributes(event)

// Step 4: Send to your analytics SDK
// attributes contains:
// {
//   "product_name": "Premium Headphones",
//   "product_id": "PROD-001",
//   "quantity": 1,
//   "price": 299.99,
//   "currency": "USD",
//   "category": "Electronics"
// }
```

### iOS Example

```swift
import shared

// Step 1: Create the data model
let product = Product(
    name: "Premium Headphones",
    productId: "PROD-001",
    quantity: 1,
    price: 299.99,
    currency: "USD",
    category: "Electronics"
)

// Step 2: Create event using factory
let factory = AnalyticFactory()
let event = factory.onProductView(attributes: product)

// Step 3: Get attributes as Dictionary
if let attributes = AnalyticDataKt.getAnalyticAttributes(event: event) as? [String: Any] {
    // Step 4: Send to your analytics SDK
    // attributes contains:
    // [
    //   "product_name": "Premium Headphones",
    //   "product_id": "PROD-001",
    //   "quantity": 1,
    //   "price": 299.99,
    //   "currency": "USD",
    //   "category": "Electronics"
    // ]
}
```

## Complete Event Flow Example

### Android: Tracking a Purchase

```kotlin
// When user completes purchase
fun onPurchaseComplete() {
    val product = Product(
        name = "Wireless Keyboard",
        productId = "PROD-002",
        quantity = 2,
        price = 89.99,
        currency = "USD",
        category = "Electronics"
    )
    
    val event = AnalyticFactory.onPurchase(product)
    val attributes = getAnalyticAttributes(event)
    
    // Log the event
    Log.d("Analytics", "Event: ${event.eventName}")
    attributes.forEach { (key, value) ->
        Log.d("Analytics", "  $key: $value")
    }
}
```

### iOS: Tracking a Purchase

```swift
// When user completes purchase
func onPurchaseComplete() {
    let product = Product(
        name: "Wireless Keyboard",
        productId: "PROD-002",
        quantity: 2,
        price: 89.99,
        currency: "USD",
        category: "Electronics"
    )
    
    let factory = AnalyticFactory()
    let event = factory.onPurchase(attributes: product)
    
    if let attributes = AnalyticDataKt.getAnalyticAttributes(event: event) as? [String: Any] {
        // Log the event
        print("Event: \(event.eventName)")
        attributes.forEach { key, value in
            print("  \(key): \(value)")
        }
    }
}
```

## Available Events

| Event | Factory Method | Use Case |
|-------|---------------|----------|
| `ProductView` | `onProductView(product)` | User views a product |
| `Purchase` | `onPurchase(product)` | User completes purchase |
| `AddToCart` | `onAddToCart(product)` | User adds item to cart |
| `RemoveFromCart` | `onRemoveFromCart(product)` | User removes item from cart |
| `ScreenView` | `onScreenView(screen)` | User navigates to screen |
| `Search` | `onSearch(search)` | User performs search |
| `UserSignUp` | `onUserSignUp(user)` | User signs up |
| `UserLogin` | `onUserLogin(user)` | User logs in |
| `UserLogout` | `onUserLogout(user)` | User logs out |

## Benefits

✅ **Single Source of Truth** - Events defined once  
✅ **Type Safety** - Compile-time checks  
✅ **Consistent Keys** - Same attribute names across platforms  
✅ **Easy Maintenance** - Add events in one place  
✅ **Platform Agnostic** - Works with any analytics SDK  

## Troubleshooting

### Android Build Issues

If Gradle sync fails:
```bash
./gradlew clean
./gradlew :shared:assembleRelease
```

### iOS Build Issues

If XCFramework build fails:
- Ensure Xcode is installed
- Ensure Xcode command line tools: `xcode-select --install`
- Try: `./gradlew clean :shared:assembleXCFramework`
