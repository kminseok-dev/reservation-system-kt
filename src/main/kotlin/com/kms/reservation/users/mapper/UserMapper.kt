package com.kms.reservation.users.mapper

import com.kms.reservation.users.domain.User
import org.apache.ibatis.annotations.Mapper
import org.apache.ibatis.annotations.Param
import java.math.BigDecimal

@Mapper
interface UserMapper {
    fun insert(user: User)
    fun findByEmail(email: String): User?
    fun findByUuid(uuid: String): User?
    fun updateBalance(
        @Param("id") id: Long,
        @Param("balance") balance: BigDecimal,
    )
}