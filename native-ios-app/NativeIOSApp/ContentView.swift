//
//  ContentView.swift
//  iosApp
//
//  Main view for the KMM Analytics Demo iOS app
//

import SwiftUI
import shared

struct ContentView: View {
    @State private var lastEvent: String = "No events tracked yet"
    
    var body: some View {
        NavigationView {
            ScrollView {
                VStack(spacing: 16) {
                    // Header
                    Text("KMM Analytics Demo")
                        .font(.title)
                        .fontWeight(.bold)
                        .padding(.top)
                    
                    Text("iOS App")
                        .font(.subheadline)
                        .foregroundColor(.gray)
                        .padding(.bottom)
                    
                    Divider()
                    
                    // Product Events Section
                    sectionTitle("Product Events")
                    
                    demoButton(title: "Track Product View") {
                        let product = Product(
                            name: "Premium Headphones",
                            productId: "PROD-001",
                            quantity: 1,
                            price: 299.99,
                            currency: "USD",
                            category: "Electronics"
                        )
                        let event = AnalyticFactory().onProductView(attributes: product)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "Product View: \(product.name)"
                    }
                    
                    demoButton(title: "Track Purchase") {
                        let product = Product(
                            name: "Wireless Keyboard",
                            productId: "PROD-002",
                            quantity: 2,
                            price: 89.99,
                            currency: "USD",
                            category: "Electronics"
                        )
                        let event = AnalyticFactory().onPurchase(attributes: product)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "Purchase: \(product.name) x\(product.quantity)"
                    }
                    
                    demoButton(title: "Track Add to Cart") {
                        let product = Product(
                            name: "USB-C Cable",
                            productId: "PROD-003",
                            quantity: 3,
                            price: 19.99,
                            currency: "USD",
                            category: "Accessories"
                        )
                        let event = AnalyticFactory().onAddToCart(attributes: product)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "Added to Cart: \(product.name)"
                    }
                    
                    Divider()
                    
                    // User Events Section
                    sectionTitle("User Events")
                    
                    demoButton(title: "Track Sign Up") {
                        let user = UserData(
                            userId: "USER-123",
                            email: "user@example.com",
                            name: "Jane Smith",
                            age: 28
                        )
                        let event = AnalyticFactory().onUserSignUp(attributes: user)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "User Sign Up: \(user.name)"
                    }
                    
                    demoButton(title: "Track Login") {
                        let user = UserData(
                            userId: "USER-123",
                            email: "user@example.com",
                            name: "Jane Smith",
                            age: 0
                        )
                        let event = AnalyticFactory().onUserLogin(attributes: user)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "User Login: \(user.name)"
                    }
                    
                    Divider()
                    
                    // Screen Events Section
                    sectionTitle("Screen Events")
                    
                    demoButton(title: "Track Screen View") {
                        let screen = ScreenData(
                            screenName: "Product Details",
                            screenClass: "ProductDetailViewController",
                            previousScreen: "Home"
                        )
                        let event = AnalyticFactory().onScreenView(attributes: screen)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "Screen View: \(screen.screenName)"
                    }
                    
                    Divider()
                    
                    // Search Events Section
                    sectionTitle("Search Events")
                    
                    demoButton(title: "Track Search") {
                        let search = SearchData(
                            query: "wireless headphones",
                            resultsCount: 42,
                            category: "Electronics"
                        )
                        let event = AnalyticFactory().onSearch(attributes: search)
                        AnalyticsManager.shared.trackEvent(event: event)
                        lastEvent = "Search: \(search.query) (\(search.resultsCount) results)"
                    }
                    
                    Divider()
                    
                    // Last Event Display
                    VStack(alignment: .leading, spacing: 8) {
                        Text("Last Event Tracked:")
                            .fontWeight(.bold)
                            .font(.subheadline)
                        
                        Text(lastEvent)
                            .font(.caption)
                            .foregroundColor(.gray)
                    }
                    .frame(maxWidth: .infinity, alignment: .leading)
                    .padding()
                    .background(Color.blue.opacity(0.1))
                    .cornerRadius(8)
                    .padding(.horizontal)
                    
                    Text("Check Xcode console for detailed analytics logs")
                        .font(.caption)
                        .foregroundColor(.gray)
                        .padding(.bottom)
                }
                .padding()
            }
            .navigationBarHidden(true)
        }
    }
    
    // MARK: - View Components
    
    private func sectionTitle(_ title: String) -> some View {
        Text(title)
            .font(.headline)
            .fontWeight(.bold)
            .frame(maxWidth: .infinity, alignment: .leading)
            .padding(.horizontal)
    }
    
    private func demoButton(title: String, action: @escaping () -> Void) -> some View {
        Button(action: action) {
            Text(title)
                .fontWeight(.medium)
                .foregroundColor(.white)
                .frame(maxWidth: .infinity)
                .padding()
                .background(Color.blue)
                .cornerRadius(10)
        }
        .padding(.horizontal)
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
