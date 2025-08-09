package com.example.navcomposewithjetpack.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.navcomposewithjetpack.utills.NavigationScreen

@Composable
fun FirstScreen(navHostController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "First Screen")
        Button(onClick = {
            navHostController.navigate(NavigationScreen.SecondScreen.route)
        }) {
            Text(text = "Go to Second Fragment")
        }

    }

}