package com.dollysharon.shambasmart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.dollysharon.shambasmart.ui.theme.SmartShambaTheme
import com.dollysharon.shambasmart.navigation.AppNavHost // adjust if needed

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartShambaTheme {
                AppNavHost()
            }
        }
    }
}
