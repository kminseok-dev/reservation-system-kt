package com.kms.reservation.product.mapper

import com.kms.reservation.product.domain.Product
import org.apache.ibatis.annotations.Mapper

@Mapper
interface ProductMapper {
    fun findAll(): List<Product>
    fun findByUuid(uuid: String): Product?
}