package com.example.navcomposewithjetpack.navigation

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navcomposewithjetpack.screens.FirstScreen
import com.example.navcomposewithjetpack.screens.SecondScreen
import com.example.navcomposewithjetpack.utills.NavigationScreen

@Composable
fun StartNavigation(context:Activity) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = NavigationScreen.FirstScreen.route){
        composable(NavigationScreen.FirstScreen.route){
            FirstScreen(navController)
        }
        composable(NavigationScreen.SecondScreen.route){
            SecondScreen(context,navController)
        }
    }
}