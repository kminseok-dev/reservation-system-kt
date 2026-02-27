package com.kms.reservation.product.mapper

import com.kms.reservation.product.domain.Product

interface ProductMapper {
    fun findAll(): List<Product>
    fun findByUuid(uuid: String): Product?
}