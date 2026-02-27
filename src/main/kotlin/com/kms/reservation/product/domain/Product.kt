package com.kms.reservation.product.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class Product(
    val id: Long = 0,
    val uuid: String = "",
    val name: String = "",
    val price: BigDecimal = BigDecimal.ZERO,
    val description: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
)
