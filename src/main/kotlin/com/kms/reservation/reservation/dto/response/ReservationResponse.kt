package com.kms.reservation.reservation.dto.response

import com.kms.reservation.reservation.domain.Reservation
import com.kms.reservation.reservation.domain.ReservationStatus
import java.time.LocalDateTime
import kotlin.uuid.Uuid

data class ReservationResponse(
    val uuid: String,
    val productUuid: String,
    val productName: String,
    val status: ReservationStatus,
    val reservedAt: LocalDateTime,
){
    companion object {
        fun from(
            reservation: Reservation,
            productUuid: String,
            productName: String,
        ) = ReservationResponse(
            uuid = reservation.uuid,
            productUuid = productUuid,
            productName = productName,
            status = reservation.status,
            reservedAt = reservation.reservedAt,

        )
    }
}
