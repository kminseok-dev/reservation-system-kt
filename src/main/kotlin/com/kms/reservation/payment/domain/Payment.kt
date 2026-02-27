package com.kms.reservation.payment.domain

import java.math.BigDecimal
import java.time.LocalDateTime

data class Payment(
    val id: Long = 0,
    val uuid: String = "",
    val reservationId: Long =0,
    val amount: BigDecimal = BigDecimal.ZERO,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val paidAt: LocalDateTime? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
)

enum class PaymentStatus {
    PENDING, COMPLETED, FAILED, REFUNDED
}