package com.kms.reservation.reservation.dto.request

import java.time.LocalDateTime

data class ReservationRequest(
    val productUuid: String,
    val reservedAt: LocalDateTime,
)
