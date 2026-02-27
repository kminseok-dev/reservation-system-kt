package com.kms.reservation.reservation.mapper

import com.kms.reservation.reservation.domain.Reservation
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param

@Mapper
interface ReservationMapper {
    fun insert(reservation: Reservation)
    fun findByUuid(uuid: String): Reservation?
    fun findByUserId(userId: Long): List<Reservation>
    fun updateStatus(
        @Param("id") id: Long,
        @Param("status") status: String
    )

}