package com.example.sanriodex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sanriodex.ui.screens.detail.DetailScreen
import com.example.sanriodex.ui.screens.list.SanrioScreen
import com.example.sanriodex.ui.screens.login.LoginScreen
import com.example.sanriodex.ui.theme.SanrioDexTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SanrioDexTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SanrioNavHost(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SanrioNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    // 🔍 Verificamos si el usuario ya está logueado
    val auth = FirebaseAuth.getInstance()
    val startDestination = if (auth.currentUser != null) "list" else "login"

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("list") {
                        // Limpiamos el historial para que no pueda volver al login con el botón atrás
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("list") {
            SanrioScreen(
                onClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
            DetailScreen(id = id)
        }
    }
}
