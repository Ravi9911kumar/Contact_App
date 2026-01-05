package com.example.call_app.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    object HomeScree1 : Routes()

    @Serializable
    data class DetailsScreen(
        val id: Int?,
        val name: String,
        val phoneNumber: String,
        val email: String,
        val address: String,
    ) : Routes()
}
