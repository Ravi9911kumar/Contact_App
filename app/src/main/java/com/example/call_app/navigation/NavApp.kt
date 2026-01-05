package com.example.call_app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.call_app.screens.AddContactScreen
import com.example.call_app.screens.HomeScreen

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun NavApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Routes.HomeScree1,

    ) {
        composable<Routes.HomeScree1> {
            HomeScreen(navController = navController)

        }
        composable<Routes.DetailsScreen> {
            val data = it.toRoute<Routes.DetailsScreen>()
            AddContactScreen(
                navController = navController,
                id = data.id,
                name = data.name,
                phoneNumber = data.phoneNumber,
                email = data.email,
                address = data.address

            )
        }
    }



}