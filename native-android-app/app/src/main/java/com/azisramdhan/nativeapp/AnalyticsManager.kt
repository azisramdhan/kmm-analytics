package com.azisramdhan.nativeapp

import android.content.Context
import android.util.Log
import com.azisramdhan.analytics.AnalyticEvent
import com.azisramdhan.analytics.getAnalyticAttributes

/**
 * Analytics Manager - Platform wrapper for analytics implementation
 */
class AnalyticsManager private constructor(private val context: Context) {
    
    companion object {
        private const val TAG = "AnalyticsManager"
        
        @Volatile
        private var instance: AnalyticsManager? = null
        
        fun getInstance(context: Context): AnalyticsManager {
            return instance ?: synchronized(this) {
                instance ?: AnalyticsManager(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }
    
    /**
     * Track analytics event
     */
    fun trackEvent(event: AnalyticEvent) {
        val eventName = when (event) {
            is AnalyticEvent.ProductView -> event.eventName
            is AnalyticEvent.Purchase -> event.eventName
            is AnalyticEvent.AddToCart -> event.eventName
            is AnalyticEvent.RemoveFromCart -> event.eventName
            is AnalyticEvent.ScreenView -> event.eventName
            is AnalyticEvent.Search -> event.eventName
            is AnalyticEvent.UserSignUp -> event.eventName
            is AnalyticEvent.UserLogin -> event.eventName
            is AnalyticEvent.UserLogout -> event.eventName
            is AnalyticEvent.CustomEvent -> event.eventName
        }
        
        val attributes = getAnalyticAttributes(event)
        sendAnalyticsEvent(eventName, attributes)
    }
    
    /**
     * Send to analytics implementation
     */
    private fun sendAnalyticsEvent(eventName: String, params: HashMap<String, Any>) {
        // Log to console
        Log.d(TAG, "📊 Event: $eventName")
        params.forEach { (key, value) ->
            Log.d(TAG, "  - $key: $value")
        }
    }
}
