package com.codevault.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.ui.draw.scale

@Composable
fun HomeScreen(onPlatformSelected: (String) -> Unit) {
    val amazonScale = remember { mutableStateOf(1f) }
    val flipkartScale = remember { mutableStateOf(1f) }
    val playstoreScale = remember { mutableStateOf(1f) }

    val amazonAnimated = animateFloatAsState(targetValue = amazonScale.value, label = "amazon")
    val flipkartAnimated = animateFloatAsState(targetValue = flipkartScale.value, label = "flipkart")
    val playstoreAnimated = animateFloatAsState(targetValue = playstoreScale.value, label = "playstore")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "CodeVault",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F1F1F),
            modifier = Modifier.padding(bottom = 40.dp)
        )

        PlatformButton(
            title = "🛍️ Amazon",
            scale = amazonAnimated.value,
            onClick = {
                amazonScale.value = 0.95f
                onPlatformSelected("Amazon")
            },
            onPress = { amazonScale.value = 0.95f },
            onRelease = { amazonScale.value = 1f }
        )

        Spacer(modifier = Modifier.height(20.dp))

        PlatformButton(
            title = "🏪 Flipkart",
            scale = flipkartAnimated.value,
            onClick = {
                flipkartScale.value = 0.95f
                onPlatformSelected("Flipkart")
            },
            onPress = { flipkartScale.value = 0.95f },
            onRelease = { flipkartScale.value = 1f }
        )

        Spacer(modifier = Modifier.height(20.dp))

        PlatformButton(
            title = "🎮 Play Store",
            scale = playstoreAnimated.value,
            onClick = {
                playstoreScale.value = 0.95f
                onPlatformSelected("PlayStore")
            },
            onPress = { playstoreScale.value = 0.95f },
            onRelease = { playstoreScale.value = 1f }
        )
    }
}

@Composable
fun PlatformButton(
    title: String,
    scale: Float,
    onClick: () -> Unit,
    onPress: () -> Unit,
    onRelease: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .scale(scale)
            .clickable {
                onPress()
                onClick()
                onRelease()
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F1F1F)
            )
        }
    }
}