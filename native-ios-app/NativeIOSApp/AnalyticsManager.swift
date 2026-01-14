//
//  AnalyticsManager.swift
//  iosApp
//
//  iOS Analytics Manager
//  This is the thin wrapper around your analytics SDK for iOS.
//

import Foundation
import shared

/// iOS Analytics Manager
///
/// This manager consumes events from the shared KMM module and sends them
/// to your chosen analytics provider.
///
/// Currently configured with console logging for demonstration.
/// Replace with your actual analytics SDK (Firebase, Mixpanel, etc.)
class AnalyticsManager {
    
    static let shared = AnalyticsManager()
    
    private init() {
        print("📊 AnalyticsManager initialized")
    }
    
    // MARK: - Public Methods
    
    /// Track an analytics event using the shared KMM event model
    ///
    /// - Parameter event: The analytics event from shared module
    func trackEvent(event: AnalyticEvent) {
        let eventName = getEventName(from: event)
        
        guard let params = AnalyticDataKt.getAnalyticAttributes(event: event) as? [String: Any] else {
            print("⚠️ Failed to convert event parameters")
            return
        }
        
        sendAnalyticsEvent(eventName: eventName, params: params)
    }
    
    // MARK: - Private Methods
    
    /// Extract event name from KMM event
    private func getEventName(from event: AnalyticEvent) -> String {
        switch event {
        case let productView as AnalyticEvent.ProductView:
            return productView.eventName
        case let purchase as AnalyticEvent.Purchase:
            return purchase.eventName
        case let addToCart as AnalyticEvent.AddToCart:
            return addToCart.eventName
        case let removeFromCart as AnalyticEvent.RemoveFromCart:
            return removeFromCart.eventName
        case let screenView as AnalyticEvent.ScreenView:
            return screenView.eventName
        case let search as AnalyticEvent.Search:
            return search.eventName
        case let userSignUp as AnalyticEvent.UserSignUp:
            return userSignUp.eventName
        case let userLogin as AnalyticEvent.UserLogin:
            return userLogin.eventName
        case let userLogout as AnalyticEvent.UserLogout:
            return userLogout.eventName
        case let customEvent as AnalyticEvent.CustomEvent:
            return customEvent.eventName
        default:
            return "unknown_event"
        }
    }
    
    /// Send event to analytics SDK
    ///
    /// Replace this implementation with your actual analytics SDK.
    /// Examples:
    /// - Firebase: Analytics.logEvent()
    /// - Mixpanel: Mixpanel.mainInstance().track()
    /// - Amplitude: Amplitude.instance().logEvent()
    private func sendAnalyticsEvent(eventName: String, params: [String: Any]) {
        // TODO: Replace with your analytics SDK
        
        // Example with Firebase Analytics:
        /*
        Analytics.logEvent(eventName, parameters: params)
        */
        
        // Example with Mixpanel:
        /*
        Mixpanel.mainInstance().track(event: eventName, properties: params)
        */
        
        // For now, just log to console
        print("📊 Analytics Event: \(eventName)")
        params.forEach { key, value in
            print("  - \(key): \(value)")
        }
    }
    
    /// Set user properties
    /// Useful for identifying users across sessions
    func setUserProperties(userId: String, properties: [String: Any]) {
        // TODO: Implement with your analytics SDK
        print("👤 User Properties Set for: \(userId)")
        properties.forEach { key, value in
            print("  - \(key): \(value)")
        }
    }
    
    /// Clear user data (e.g., on logout)
    func clearUserData() {
        // TODO: Implement with your analytics SDK
        print("🔄 User Data Cleared")
    }
}
