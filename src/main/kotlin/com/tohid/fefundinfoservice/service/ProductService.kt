package com.tohid.fefundinfoservice.service

import com.tohid.fefundinfoservice.controller.dtos.ProductResponse
import com.tohid.fefundinfoservice.controller.dtos.RawProduct
import com.tohid.fefundinfoservice.controller.dtos.toProductResponse
import org.springframework.stereotype.Service

@Service
class ProductService {
    fun processProducts(products: List<RawProduct>): List<ProductResponse> =
        products
            .sortedByDescending { it.figures.sideYieldPa }
            .map { it.toProductResponse() }
}
