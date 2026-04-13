package com.test.app.ui.navigation

sealed class Screen(val route: String) {
    object Result : Screen("result")
    object Sum : Screen("sum")
}
