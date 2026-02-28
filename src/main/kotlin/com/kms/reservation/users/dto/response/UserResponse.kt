package com.kms.reservation.users.dto.response

import com.kms.reservation.users.domain.User
import java.math.BigDecimal

data class UserResponse(
    val uuid: String,
    val email: String,
    val name: String,
    val balance: BigDecimal,
) {
    companion object {
        fun from(user: User) = UserResponse(
            uuid = user.uuid,
            email = user.email,
            name = user.name,
            balance = user.balance,
        )
    }
}