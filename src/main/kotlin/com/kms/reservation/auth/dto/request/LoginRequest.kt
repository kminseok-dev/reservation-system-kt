package com.kms.reservation.auth.dto.request

data class LoginRequest(
    val email: String,
    val password: String,
)
