package com.azisramdhan.nativeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.azisramdhan.analytics.*

class MainActivity : ComponentActivity() {
    
    private lateinit var analyticsManager: AnalyticsManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        analyticsManager = AnalyticsManager.getInstance(this)
        
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colors.background
                ) {
                    AnalyticsDemo(analyticsManager)
                }
            }
        }
    }
}

@Composable
fun AnalyticsDemo(analyticsManager: AnalyticsManager) {
    var lastEvent by remember { mutableStateOf("No events tracked") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "KMM Analytics Demo",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )
        
        Divider(modifier = Modifier.padding(vertical = 8.dp))
        
        SectionTitle("Product Events")
        
        DemoButton("Track Product View") {
            val product = Product(
                name = "Premium Headphones",
                productId = "PROD-001",
                quantity = 1,
                price = 299.99,
                currency = "USD",
                category = "Electronics"
            )
            val event = AnalyticFactory.onProductView(product)
            analyticsManager.trackEvent(event)
            lastEvent = "Product View: ${product.name}"
        }
        
        DemoButton("Track Purchase") {
            val product = Product(
                name = "Wireless Keyboard",
                productId = "PROD-002",
                quantity = 2,
                price = 89.99,
                currency = "USD",
                category = "Electronics"
            )
            val event = AnalyticFactory.onPurchase(product)
            analyticsManager.trackEvent(event)
            lastEvent = "Purchase: ${product.name}"
        }
        
        DemoButton("Track Add to Cart") {
            val product = Product(
                name = "USB-C Cable",
                productId = "PROD-003",
                quantity = 3,
                price = 19.99,
                currency = "USD",
                category = "Accessories"
            )
            val event = AnalyticFactory.onAddToCart(product)
            analyticsManager.trackEvent(event)
            lastEvent = "Add to Cart: ${product.name}"
        }
        
        Divider(modifier = Modifier.padding(vertical = 16.dp))
        
        SectionTitle("User Events")
        
        DemoButton("Track User Sign Up") {
            val user = UserData(
                userId = "USER-123",
                email = "user@azisramdhan.com",
                name = "John Doe",
                age = 28
            )
            val event = AnalyticFactory.onUserSignUp(user)
            analyticsManager.trackEvent(event)
            lastEvent = "User Sign Up: ${user.name}"
        }
        
        DemoButton("Track User Login") {
            val user = UserData(
                userId = "USER-123",
                email = "user@azisramdhan.com",
                name = "John Doe"
            )
            val event = AnalyticFactory.onUserLogin(user)
            analyticsManager.trackEvent(event)
            lastEvent = "User Login: ${user.name}"
        }
        
        Divider(modifier = Modifier.padding(vertical = 16.dp))
        
        SectionTitle("Other Events")
        
        DemoButton("Track Screen View") {
            val screen = ScreenData(
                screenName = "Product Details",
                screenClass = "ProductDetailActivity",
                previousScreen = "Home"
            )
            val event = AnalyticFactory.onScreenView(screen)
            analyticsManager.trackEvent(event)
            lastEvent = "Screen View: ${screen.screenName}"
        }
        
        DemoButton("Track Search") {
            val search = SearchData(
                query = "wireless headphones",
                resultsCount = 42,
                category = "Electronics"
            )
            val event = AnalyticFactory.onSearch(search)
            analyticsManager.trackEvent(event)
            lastEvent = "Search: ${search.query}"
        }
        
        Divider(modifier = Modifier.padding(vertical = 16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            elevation = 4.dp,
            backgroundColor = Color(0xFFE3F2FD)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Last Event:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(lastEvent, fontSize = 12.sp, color = Color.DarkGray)
            }
        }
        
        Text(
            "Check Logcat for event details",
            fontSize = 12.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 12.dp)
    )
}

@Composable
fun DemoButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = Color(0xFF2196F3),
            contentColor = Color.White
        )
    ) {
        Text(text)
    }
}
