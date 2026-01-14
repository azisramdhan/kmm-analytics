# Native iOS App

iOS application demonstrating KMM shared analytics library integration.

## Prerequisites

- macOS 12.0 or later
- Xcode 14.0 or later
- iOS deployment target: 14.0+

## Setup Instructions

### Step 1: Build the Shared Library

First, build the KMM shared library to generate the `.xcframework`:

**For Apple Silicon Macs (M1/M2/M3):**

```bash
cd ../kmm-shared-library
./gradlew :shared:assembleXCFramework
```

**For Intel Macs:**

```bash
cd ../kmm-shared-library
./gradlew :shared:assembleXCFrameworkIntel
```

This creates: `shared/build/XCFrameworks/release/shared.xcframework`

### Step 2: Create Xcode Project

1. Open Xcode
2. **File → New → Project**
3. Select **iOS → App**
4. Configure:
   - Product Name: `NativeIOSApp`
   - Team: (your team)
   - Organization Identifier: `com.azisramdhan`
   - Bundle Identifier: `com.azisramdhan.NativeIOSApp`
   - Interface: **SwiftUI**
   - Language: **Swift**
5. Save in the `native-ios-app/` directory

### Step 3: Add Swift Files

1. In Xcode, delete the default files:
   - `ContentView.swift` (we have our own)
   - `NativeIOSAppApp.swift` (we have our own)

2. Add our Swift files to the project:
   - Drag `NativeIOSApp/NativeIOSAppApp.swift` into Xcode
   - Drag `NativeIOSApp/ContentView.swift` into Xcode
   - Drag `NativeIOSApp/AnalyticsManager.swift` into Xcode
   - Ensure "Copy items if needed" is **unchecked**
   - Ensure "Add to targets" has `NativeIOSApp` **checked**

### Step 4: Add XCFramework

1. In Xcode, select the project in Project Navigator
2. Select the `NativeIOSApp` target
3. Go to **General** tab
4. Scroll to **Frameworks, Libraries, and Embedded Content**
5. Click the **+** button
6. Click **Add Other... → Add Files...**
7. Navigate to: `../kmm-shared-library/shared/build/XCFrameworks/release/`
8. Select `shared.xcframework`
9. Click **Open**
10. Ensure "Embed & Sign" is selected (not "Do Not Embed")

### Step 5: Run the App

1. Select a simulator (e.g., iPhone 15)
2. Click **Run** ▶️ or press `Cmd+R`

## Project Structure

```
native-ios-app/
├── NativeIOSApp/
│   ├── NativeIOSAppApp.swift          # App entry point
│   ├── ContentView.swift               # Demo UI
│   └── AnalyticsManager.swift          # Analytics wrapper
├── NativeIOSApp.xcodeproj              # Xcode project (you create this)
└── README.md
```

## How It Works

### Integration

Import the shared framework in Swift:

```swift
import shared
```

### Using Shared Analytics

#### Step 1: Import

```swift
import shared
```

#### Step 2: Create Data Model

```swift
let product = Product(
    name: "Premium Headphones",
    productId: "PROD-001",
    quantity: 1,
    price: 299.99,
    currency: "USD",
    category: "Electronics"
)
```

#### Step 3: Create Event with Factory

```swift
let factory = AnalyticFactory()
let event = factory.onProductView(attributes: product)
```

#### Step 4: Get Attributes

```swift
if let attributes = AnalyticDataKt.getAnalyticAttributes(event: event) as? [String: Any] {
    // attributes is a Swift Dictionary
}
```

#### Step 5: Send to Analytics

```swift
trackEvent(event: event.eventName, params: attributes)
```

### Complete Example

```swift
import SwiftUI
import shared

struct ProductView: View {
    let product: Product
    
    var body: some View {
        VStack {
            // Your UI here
        }
        .onAppear {
            trackProductView()
        }
    }
    
    private func trackProductView() {
        let product = Product(
            name: "Wireless Keyboard",
            productId: "PROD-002",
            quantity: 1,
            price: 89.99,
            currency: "USD",
            category: "Electronics"
        )
        
        let factory = AnalyticFactory()
        let event = factory.onProductView(attributes: product)
        
        AnalyticsManager.shared.trackEvent(event: event)
    }
}
```

### AnalyticsManager Implementation

The `AnalyticsManager` wraps the shared library:

```swift
import shared

class AnalyticsManager {
    static let shared = AnalyticsManager()
    
    private init() {}
    
    func trackEvent(event: AnalyticEvent) {
        let eventName = getEventName(from: event)
        
        guard let params = AnalyticDataKt.getAnalyticAttributes(event: event) as? [String: Any] else {
            return
        }
        
        sendAnalyticsEvent(eventName: eventName, params: params)
    }
    
    private func sendAnalyticsEvent(eventName: String, params: [String: Any]) {
        // Your analytics implementation here
        print("📊 Event: \(eventName)")
        params.forEach { key, value in
            print("  \(key): \(value)")
        }
    }
}
```

## Available Events

### Product Events

```swift
// Product View
let event = AnalyticFactory().onProductView(attributes: product)

// Purchase
let event = AnalyticFactory().onPurchase(attributes: product)

// Add to Cart
let event = AnalyticFactory().onAddToCart(attributes: product)

// Remove from Cart
let event = AnalyticFactory().onRemoveFromCart(attributes: product)
```

### User Events

```swift
let user = UserData(
    userId: "USER-123",
    email: "user@azisramdhan.com",
    name: "Jane Doe",
    age: 28
)

// Sign Up
let event = AnalyticFactory().onUserSignUp(attributes: user)

// Login
let event = AnalyticFactory().onUserLogin(attributes: user)

// Logout
let event = AnalyticFactory().onUserLogout(attributes: user)
```

### Other Events

```swift
// Screen View
let screen = ScreenData(
    screenName: "Product Details",
    screenClass: "ProductDetailView",
    previousScreen: "Home"
)
let event = AnalyticFactory().onScreenView(attributes: screen)

// Search
let search = SearchData(
    query: "wireless headphones",
    resultsCount: 42,
    category: "Electronics"
)
let event = AnalyticFactory().onSearch(attributes: search)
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

All events are logged to Xcode console.

## Viewing Event Logs

1. Run the app in Xcode
2. Open **Debug Area** (Cmd+Shift+Y)
3. Click any demo button
4. View event details in console:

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
# 1. Rebuild the XCFramework
cd ../kmm-shared-library
./gradlew clean

# Apple Silicon Mac:
./gradlew :shared:assembleXCFramework

# OR Intel Mac:
./gradlew :shared:assembleXCFrameworkIntel

# 2. In Xcode
# Product → Clean Build Folder (Cmd+Shift+K)
# Product → Build (Cmd+B)
```

If issues persist:
1. Remove `shared.xcframework` from project
2. Re-add it following Step 4 above

## Troubleshooting

### Issue: "No such module 'shared'"

**Solution:**
1. Ensure XCFramework is built: 
   ```bash
   cd ../kmm-shared-library
   # Apple Silicon Mac:
   ./gradlew :shared:assembleXCFramework
   # OR Intel Mac:
   ./gradlew :shared:assembleXCFrameworkIntel
   ```
2. In Xcode, verify framework is added:
   - Target → General → Frameworks, Libraries, and Embedded Content
   - Should show `shared.xcframework` with "Embed & Sign"
3. Clean build folder: **Product → Clean Build Folder** (Cmd+Shift+K)
4. Rebuild: **Product → Build** (Cmd+B)

### Issue: "Building for iOS Simulator, but linking in dylib built for iOS"

**Solution:**
This means you're using a regular framework instead of XCFramework.
- Use XCFramework (built with `assembleXCFramework`)
- XCFramework supports both device and simulator

### Issue: Swift files not found

**Solution:**
1. Ensure Swift files are in the project:
   - Project Navigator → should see the 3 Swift files
2. Check target membership:
   - Select a Swift file
   - File Inspector (right panel) → Target Membership
   - Ensure `NativeIOSApp` is checked

### Issue: Build succeeds but app crashes on launch

**Solution:**
1. Check console for error messages
2. Verify framework is embedded: Target → General → "Embed & Sign"
3. Verify bundle identifier matches: `com.azisramdhan.NativeIOSApp`

## Benefits

✅ **Type-safe events** from shared module  
✅ **Consistent parameters** across platforms  
✅ **Easy maintenance** - update library, rebuild framework  
✅ **No duplication** - events defined once in KMM  
✅ **Native Swift integration** - seamless KMM interop
