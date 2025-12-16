package com.example.wishlistapp

sealed class Screen(val route:String) {
    object homeScreen : Screen("home_screen")
    object AddScreen : Screen("wish_screen")
}