package com.kms.reservation.payment.mapper

import com.kms.reservation.payment.domain.Payment
import org.apache.ibatis.annotations.Param

interface PaymentMapper {
    fun insert(payment: Payment)
    fun findByReservationId(reservationId: Long): Payment?
    fun updateStatus(
        @Param("id") id: Long,
        @Param("status") status: String,
    )
}