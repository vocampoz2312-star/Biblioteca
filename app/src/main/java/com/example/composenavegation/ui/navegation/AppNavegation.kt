package com.example.composenavegation.ui.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.composenavegation.ui.screens.Home
import com.example.composenavegation.ui.screens.Register

@Composable
fun AppNavegation(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable( route = "home" ){
            Home(navController)
        }
        composable(
            route = "register/{id}?nombre={nombre}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.IntType
                },
                navArgument("nombre"){
                    type = NavType.StringType
                }
            )
            ){data ->

            val nombre = data.arguments?.getString("nombre")?:"X"
            val id = data.arguments?.getInt("id")?:0

            Register(navController,id,nombre)
        }

    }
}