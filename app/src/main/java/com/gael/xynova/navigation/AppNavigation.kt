package com.gael.xynova.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.gael.xynova.data.repository.EjercicioRepository
import com.gael.xynova.data.repository.SuplementoRepository
import com.gael.xynova.screens.entrenamiento.WorkoutSessionScreen
import com.gael.xynova.screens.exercise.ExerciseScreen
import com.gael.xynova.screens.estadisticas.EstadisticasScreen
import com.gael.xynova.screens.home.HomeScreen
import com.gael.xynova.screens.login.LoginScreen
import com.gael.xynova.screens.nutricion.NutricionScreen
import com.gael.xynova.screens.perfil.PerfilScreen
import com.gael.xynova.screens.reto.RetoSentadillaScreen
import com.gael.xynova.screens.rutinas.DetalleRutinaScreen
import com.gael.xynova.screens.rutinas.RutinasScreen
import com.gael.xynova.screens.suplementacion.DetalleSuplementoScreen
import com.gael.xynova.screens.suplementacion.SuplementacionScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(
                onLoginClick = {
                    navController.navigate("home") {
                        popUpTo("login") {
                            inclusive = true
                        }

                        launchSingleTop = true
                    }
                }
            )

        }

        composable("home") {

            HomeScreen(
                onRutinasClick = {
                    navController.navigate("rutinas")
                },
                onNutricionClick = {
                    navController.navigate("nutricion")
                },
                onPerfilClick = {
                    navController.navigate("perfil")
                },
                onSuplementosClick = {
                    navController.navigate("suplementacion")
                },
                onEstadisticasClick = {
                    navController.navigate("estadisticas")
                },
                onRetoSentadillasClick = {
                    navController.navigate("retoSentadillas")
                }
            )

        }

        composable("estadisticas") {
            EstadisticasScreen()
        }

        composable("perfil") {
            PerfilScreen()
        }

        composable("nutricion") {
            NutricionScreen()
        }

        composable("retoSentadillas") {
            RetoSentadillaScreen()
        }

        composable("suplementacion") {

            SuplementacionScreen(
                onSuplementoClick = { suplementoId ->
                    navController.navigate(
                        "detalleSuplemento/$suplementoId"
                    )
                }
            )

        }

        composable(
            route = "detalleSuplemento/{suplementoId}",
            arguments = listOf(
                navArgument("suplementoId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val suplementoId =
                backStackEntry.arguments?.getInt("suplementoId")
                    ?: return@composable

            SuplementoRepository
                .obtenerPorId(suplementoId)
                ?.let { suplemento ->

                    DetalleSuplementoScreen(
                        suplemento = suplemento
                    )

                }

        }

        composable("rutinas") {

            RutinasScreen(
                onRutinaClick = { rutinaId ->
                    navController.navigate(
                        "detalleRutina/$rutinaId"
                    )
                }
            )

        }

        composable(
            route = "detalleRutina/{rutinaId}",
            arguments = listOf(
                navArgument("rutinaId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val rutinaId =
                backStackEntry.arguments?.getInt("rutinaId")
                    ?: return@composable

            DetalleRutinaScreen(
                rutinaId = rutinaId,
                onEjercicioClick = { ejercicioId ->
                    navController.navigate(
                        "exercise/$rutinaId/$ejercicioId"
                    )
                },
                onIniciarRutina = {
                    navController.navigate(
                        "workout/$rutinaId"
                    )
                }
            )

        }

        composable(
            route = "exercise/{rutinaId}/{ejercicioId}",
            arguments = listOf(
                navArgument("rutinaId") {
                    type = NavType.IntType
                },
                navArgument("ejercicioId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val rutinaId =
                backStackEntry.arguments?.getInt("rutinaId")
                    ?: return@composable

            val ejercicioId =
                backStackEntry.arguments?.getInt("ejercicioId")
                    ?: return@composable

            EjercicioRepository
                .obtenerEjercicioPorId(ejercicioId)
                ?.let { ejercicio ->

                    ExerciseScreen(
                        ejercicio = ejercicio,
                        onStartWorkout = {
                            navController.navigate(
                                "workout/$rutinaId"
                            )
                        }
                    )

                }

        }

        composable(
            route = "workout/{rutinaId}",
            arguments = listOf(
                navArgument("rutinaId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val rutinaId =
                backStackEntry.arguments?.getInt("rutinaId")
                    ?: return@composable

            WorkoutSessionScreen(
                ejercicios =
                    EjercicioRepository.obtenerEjerciciosPorRutina(
                        rutinaId
                    ),
                onFinishWorkout = {
                    navController.navigate("home") {
                        popUpTo("home") {
                            inclusive = false
                        }

                        launchSingleTop = true
                    }
                }
            )

        }

    }

}