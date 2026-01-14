package com.tohid.fefundinfoservice.controller

import com.tohid.fefundinfoservice.controller.dtos.ProductResponse
import com.tohid.fefundinfoservice.controller.dtos.RawProduct
import com.tohid.fefundinfoservice.service.ProductService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/products")
class ProductController(
    private val productService: ProductService,
) {
    @PostMapping("/process")
    fun uploadProducts(
        @RequestBody products: List<RawProduct>,
    ): List<ProductResponse> = productService.processProducts(products)
}
