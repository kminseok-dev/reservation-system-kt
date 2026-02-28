package com.kms.reservation.auth.dto.response

data class TokenResponse(
    val accessToken: String,
    val tokenType: String = "Bearer",
)
