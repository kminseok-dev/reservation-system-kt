package com.kms.reservation.product.dto.response

import com.kms.reservation.product.domain.Product
import java.math.BigDecimal

data class ProductResponse(
    val uuid: String,
    val name: String,
    val price: BigDecimal,
    val description: String?,
) {
    companion object {
        fun from(product: Product) = ProductResponse(
            uuid = product.uuid,
            name = product.name,
            price = product.price,
            description = product.description,
        )
    }
}
