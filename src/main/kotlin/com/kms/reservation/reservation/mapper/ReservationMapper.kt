package com.kms.reservation.reservation.mapper

import com.kms.reservation.reservation.domain.Reservation
import com.kms.reservation.reservation.domain.ReservationStatus
import org.apache.ibatis.annotations.Param

interface ReservationMapper {
    fun insert(reservation: Reservation)
    fun findByUuid(uuid: String): Reservation?
    fun findByUserId(userId: Long): List<Reservation>
    fun updateStatus(
        @Param("id") id: Long,
        @Param("status") status: String
    )

}