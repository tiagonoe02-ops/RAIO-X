package com.raiox.network

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.raiox.network.ui.RaioXApp
import com.raiox.network.ui.theme.RaioXTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RaioXTheme {
                RaioXApp()
            }
        }
    }
}
