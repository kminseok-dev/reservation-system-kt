package com.kms.reservation.refund.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class Refund (
    val id: Long = 0,
    val uuid: String = "",
    val paymentId: Long = 0,
    val amount: BigDecimal = BigDecimal.ZERO,
    val reason: String? = null,
    val refundedAt: LocalDateTime = LocalDateTime.now(),
    val createdAt: LocalDateTime = LocalDateTime.now()
)