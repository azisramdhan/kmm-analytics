# Native Android App

Android application demonstrating KMM shared analytics library integration.

## Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 11 or higher
- Android SDK API 24+

## Setup Instructions

### Step 1: Build the Shared Library

First, build the KMM shared library to generate the `.aar` file:

```bash
cd ../kmm-shared-library
./gradlew :shared:assembleRelease
```

This creates: `shared/build/outputs/aar/shared-release.aar`

### Step 2: Copy AAR to Android Project

Copy the generated AAR file to the Android app's libs folder:

```bash
cp shared/build/outputs/aar/shared-release.aar \
   ../native-android-app/app/libs/
```

Or manually:
1. Navigate to `kmm-shared-library/shared/build/outputs/aar/`
2. Copy `shared-release.aar`
3. Paste into `native-android-app/app/libs/`

### Step 3: Open in Android Studio

1. Launch Android Studio
2. **File → Open**
3. Select the `native-android-app` folder
4. Wait for Gradle sync to complete
5. Click **Run** ▶️

## Project Structure

```
native-android-app/
├── app/
│   ├── libs/
│   │   └── shared-release.aar          # KMM library
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   └── java/com/azisramdhan/nativeapp/
│   │       ├── MainActivity.kt          # Demo UI
│   │       └── AnalyticsManager.kt      # Analytics wrapper
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## How It Works

### Integration

The app consumes the shared library as a local AAR:

```kotlin
// app/build.gradle.kts
dependencies {
    implementation(files("libs/shared-release.aar"))
}
```

### Using Shared Analytics

#### Step 1: Import

```kotlin
import com.azisramdhan.analytics.*
```

#### Step 2: Create Data Model

```kotlin
val product = Product(
    name = "Premium Headphones",
    productId = "PROD-001",
    quantity = 1,
    price = 299.99,
    currency = "USD",
    category = "Electronics"
)
```

#### Step 3: Create Event with Factory

```kotlin
val event = AnalyticFactory.onProductView(product)
```

#### Step 4: Get Attributes

```kotlin
val attributes = getAnalyticAttributes(event)
```

#### Step 5: Send to Analytics

```kotlin
sendAnalyticsEvent(event.eventName, attributes)
```

### Complete Example

```kotlin
class ProductActivity : AppCompatActivity() {
    
    private val analyticsManager by lazy {
        AnalyticsManager.getInstance(this)
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Track product view
        trackProductView()
    }
    
    private fun trackProductView() {
        val product = Product(
            name = "Wireless Keyboard",
            productId = "PROD-002",
            quantity = 1,
            price = 89.99,
            currency = "USD",
            category = "Electronics"
        )
        
        val event = AnalyticFactory.onProductView(product)
        analyticsManager.trackEvent(event)
    }
}
```

### AnalyticsManager Implementation

The `AnalyticsManager` wraps the shared library:

```kotlin
class AnalyticsManager private constructor(private val context: Context) {
    
    fun trackEvent(event: AnalyticEvent) {
        val eventName = when (event) {
            is AnalyticEvent.ProductView -> event.eventName
            is AnalyticEvent.Purchase -> event.eventName
            // ... other events
        }
        
        val attributes = getAnalyticAttributes(event)
        sendAnalyticsEvent(eventName, attributes)
    }
    
    private fun sendAnalyticsEvent(eventName: String, params: HashMap<String, Any>) {
        // Your analytics implementation here
        Log.d("Analytics", "Event: $eventName")
        params.forEach { (key, value) ->
            Log.d("Analytics", "  $key: $value")
        }
    }
}
```

## Available Events

### Product Events

```kotlin
// Product View
val event = AnalyticFactory.onProductView(product)

// Purchase
val event = AnalyticFactory.onPurchase(product)

// Add to Cart
val event = AnalyticFactory.onAddToCart(product)

// Remove from Cart
val event = AnalyticFactory.onRemoveFromCart(product)
```

### User Events

```kotlin
val user = UserData(
    userId = "USER-123",
    email = "user@azisramdhan.com",
    name = "John Doe",
    age = 28
)

// Sign Up
val event = AnalyticFactory.onUserSignUp(user)

// Login
val event = AnalyticFactory.onUserLogin(user)

// Logout
val event = AnalyticFactory.onUserLogout(user)
```

### Other Events

```kotlin
// Screen View
val screen = ScreenData(
    screenName = "Product Details",
    screenClass = "ProductDetailActivity",
    previousScreen = "Home"
)
val event = AnalyticFactory.onScreenView(screen)

// Search
val search = SearchData(
    query = "wireless headphones",
    resultsCount = 42,
    category = "Electronics"
)
val event = AnalyticFactory.onSearch(search)
```

## Demo App Features

The app includes a demo UI with buttons to test all event types:

- **Product View** - Track when user views a product
- **Purchase** - Track when user completes a purchase
- **Add to Cart** - Track when user adds item to cart
- **User Sign Up** - Track user registration
- **User Login** - Track user login
- **Screen View** - Track screen navigation
- **Search** - Track search queries

All events are logged to Logcat with tag `AnalyticsManager`.

## Viewing Event Logs

1. Run the app in Android Studio
2. Open **Logcat** (Alt+6 or View → Tool Windows → Logcat)
3. Filter by tag: `AnalyticsManager`
4. Click any demo button
5. View event details:

```
📊 Event: product_view
  product_name: Premium Headphones
  product_id: PROD-001
  quantity: 1
  price: 299.99
  currency: USD
  category: Electronics
```

## Updating the Library

When the KMM library is updated:

```bash
# 1. Rebuild the AAR
cd ../kmm-shared-library
./gradlew clean
./gradlew :shared:assembleRelease

# 2. Copy new AAR
cp shared/build/outputs/aar/shared-release.aar \
   ../native-android-app/app/libs/

# 3. Sync in Android Studio
# File → Sync Project with Gradle Files

# 4. Clean and rebuild
./gradlew clean build
```

## Troubleshooting

### Issue: "Unresolved reference: AnalyticFactory"

**Solution:**
1. Ensure `shared-release.aar` is in `app/libs/` folder
2. Check `app/build.gradle.kts` has: `implementation(files("libs/shared-release.aar"))`
3. Sync Gradle: **File → Sync Project with Gradle Files**
4. Clean build: `./gradlew clean build`

### Issue: Gradle sync fails

**Solution:**
1. Check JDK version: Settings → Build → Build Tools → Gradle → Gradle JDK (should be 11+)
2. Invalidate caches: **File → Invalidate Caches / Restart**
3. Check internet connection (for dependencies)

### Issue: App crashes on launch

**Solution:**
1. Check Logcat for error messages
2. Verify `shared-release.aar` is properly included
3. Ensure minSdk is set to 24 or higher

## Benefits

✅ **Type-safe events** from shared module  
✅ **Consistent parameters** across platforms  
✅ **Easy maintenance** - update library, copy AAR  
✅ **No duplication** - events defined once in KMM  
✅ **Compile-time safety** - errors caught at build time
