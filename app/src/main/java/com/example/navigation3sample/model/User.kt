package com.example.navigation3sample.model

data class User(
    val userId: Long,
    val userName: String,
    val email: String,
)

val sampleUser = User(
    userId = 42L,
    userName = "Med",
    email = "med@example.com",
)