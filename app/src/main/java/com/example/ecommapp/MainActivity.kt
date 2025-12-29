package com.example.ecommapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController
import com.example.ecommapp.data.model.AuthState
import com.example.ecommapp.data.repository.AuthRepository
import com.example.ecommapp.ui.navigation.AppNavHost
import com.example.ecommapp.ui.navigation.Routes
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val navController = rememberNavController()
            val authState by authRepository.authState.collectAsState()

            LaunchedEffect(authState) {
                if (authState is AuthState.Unauthenticated) {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) // 🚨 clears entire back stack
                    }
                }
            }

            AppNavHost(navController = navController)
        }

    }
}