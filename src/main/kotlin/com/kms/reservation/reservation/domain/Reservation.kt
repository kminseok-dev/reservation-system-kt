package com.kms.reservation.reservation.domain

import java.time.LocalDateTime

data class Reservation(
    val id: Long = 0,
    val uuid: String = "",
    val name: String = "",
    val userId: Long = 0,
    val productId: Long = 0,
    val status: ReservationStatus = ReservationStatus.PENDING,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val reservedAt: LocalDateTime = LocalDateTime.now(),
)

enum class ReservationStatus {
    PENDING, CONFIRMED, CANCELLED
}
