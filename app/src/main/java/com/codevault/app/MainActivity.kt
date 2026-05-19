package com.codevault.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.codevault.app.ui.screens.HomeScreen
import com.codevault.app.ui.screens.CodesScreen
import com.codevault.app.ui.theme.CodeVaultTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CodeVaultTheme {
                val selectedPlatform = remember { mutableStateOf<String?>(null) }

                Surface(
                    modifier = androidx.compose.foundation.layout.fillMaxSize(),
                    color = androidx.compose.ui.graphics.Color.White
                ) {
                    if (selectedPlatform.value == null) {
                        HomeScreen(onPlatformSelected = { platform ->
                            selectedPlatform.value = platform
                        })
                    } else {
                        CodesScreen(
                            platform = selectedPlatform.value!!,
                            onBackClick = { selectedPlatform.value = null }
                        )
                    }
                }
            }
        }
    }
}