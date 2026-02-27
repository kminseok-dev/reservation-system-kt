package com.kms.reservation.refund.dto.response

import com.kms.reservation.refund.domain.Refund
import java.math.BigDecimal
import java.time.LocalDateTime

data class RefundResponse(
    val uuid: String,
    val amount: BigDecimal,
    val reason: String,
    val refundedAt: LocalDateTime,
){
    companion object {
        fun from(refund: Refund) = RefundResponse(
            uuid = refund.uuid,
            amount = refund.amount,
            reason = refund.reason
        )
    }
}
