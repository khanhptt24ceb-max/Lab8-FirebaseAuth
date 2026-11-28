package com.example.midterm

sealed class Screen(val rout: String) {
    object Home : Screen(rout = "home")
    object Signin : Screen(rout = "signin")
    object Signup : Screen(rout = "signup")
}
