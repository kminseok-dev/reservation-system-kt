package com.kms.reservation.refund.mapper

import com.kms.reservation.refund.domain.Refund
import org.apache.ibatis.annotations.Mapper

@Mapper
interface RefundMapper {
    fun insert(refund: Refund)
}