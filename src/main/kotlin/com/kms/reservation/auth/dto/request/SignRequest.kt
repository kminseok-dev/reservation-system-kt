package com.kms.reservation.auth.dto.request

data class SignRequest(
    val email: String,
    val password: String,
    val name: String,
)
