package com.kms.reservation.refund.dto.request

import com.kms.reservation.refund.domain.Refund
import java.math.BigDecimal
import java.time.LocalDateTime

data class RefundRequest(
    val uuid: String,
)
