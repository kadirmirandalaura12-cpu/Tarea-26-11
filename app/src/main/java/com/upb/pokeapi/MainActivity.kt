package com.upb.pokeapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.upb.pokeapi.ui.detalle.DetallePokemonScreen
import com.upb.pokeapi.ui.list.ListaPokemonScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "lista") {
                        composable("lista") {
                            ListaPokemonScreen(
                                onPokemonClick = { nombre -> navController.navigate("detalle/$nombre") },
                                onIrPublicar = {},
                                onIrDirectorio = {}
                            )
                        }
                        composable(
                            route = "detalle/{nombre}",
                            arguments = listOf(navArgument("nombre") { type = NavType.StringType })
                        ) { entrada ->
                            val nombre = entrada.arguments?.getString("nombre") ?: ""
                            DetallePokemonScreen(nombre = nombre, onVolver = { navController.popBackStack() })
                        }
                    }
                }
            }
        }
    }
}
