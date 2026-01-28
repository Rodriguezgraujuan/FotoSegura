package com.example.fotosegura

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.fragment.app.FragmentActivity


class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var autenticado by remember { mutableStateOf(false) }

            if (!autenticado) {
                BiometricAuthScreen {
                    autenticado = true
                }
            } else {
                CameraScreen()
            }
        }
    }
}
