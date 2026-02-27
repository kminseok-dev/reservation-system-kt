package com.kms.reservation.payment.dto.response

import com.kms.reservation.payment.domain.Payment
import com.kms.reservation.payment.domain.PaymentStatus
import java.math.BigDecimal
import java.time.LocalDateTime

data class PaymentResponse(
    val uuid: String,
    val reservationUuid: String,
    val amount: BigDecimal,
    val status: PaymentStatus,
    val paidAt: LocalDateTime?,
){
    companion object {
        fun from(payment: Payment, reservationUuid: String) = PaymentResponse(
            uuid = payment.uuid,
            reservationUuid = reservationUuid,
            amount = payment.amount,
            status = payment.status,
            paidAt = payment.paidAt,
        )
    }
}
