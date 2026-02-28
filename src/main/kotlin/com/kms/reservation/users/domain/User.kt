package com.kms.reservation.users.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class User(
    val id: Long = 0,
    val uuid: String = "",
    val email: String = "",
    val password: String = "",
    val name: String = "",
    val balance: BigDecimal = BigDecimal.ZERO,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
)
