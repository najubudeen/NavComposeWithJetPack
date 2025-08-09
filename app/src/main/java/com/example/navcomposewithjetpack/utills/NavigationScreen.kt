package com.example.navcomposewithjetpack.utills

sealed class NavigationScreen(val route:String) {
    object FirstScreen:NavigationScreen("firstscreen")
    object SecondScreen:NavigationScreen("secondscreen")

}