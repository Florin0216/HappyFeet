package com.example.happyfeet.navigation

sealed class Screen(val rout: String) {
    object Home: Screen("home_screen")
    object Track: Screen("track_screen")
    object Report: Screen("report_screen")
    object Account: Screen("account_screen")
}