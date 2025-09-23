package com.example.myapplication

sealed class Screen (val route : String) {
    object Mainscreen : Screen(route = "main_screen")
    object Detaiscreen : Screen(route = "detail_screen")
    object EditScreen : Screen(route = "edit_screen")
}