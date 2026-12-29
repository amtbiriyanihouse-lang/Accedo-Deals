
package com.accedo.deals

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AccedoDealsApp()
        }
    }
}

@Composable
fun AccedoDealsApp() {
    val dark = Color(0xFF101522)
    val green = Color(0xFF16C784)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(dark)
                .padding(20.dp)
        ) {
            Text(
                "ACEDO DEALS",
                color = green,
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                "Smart shopping. Better deals.",
                color = Color.LightGray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                "Discover today's deals",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(15.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    DealCard("Electronics", "Amazing gadgets at great prices", green)
                }
                item {
                    DealCard("Mobile Accessories", "Upgrade your mobile experience", green)
                }
                item {
                    DealCard("Electrical", "Explore useful electrical products", green)
                }
                item {
                    DealCard("Special Offers", "Discover exciting shopping offers", green)
                }
            }
        }
    }
}

@Composable
fun DealCard(
    title: String,
    description: String,
    green: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF202B3B)
        )
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                title,
                color = green,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(7.dp))

            Text(
                description,
                color = Color.White,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "EXPLORE DEALS →",
                color = green,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
